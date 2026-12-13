/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.Controller;

import com.mycompany.kedaikopiferdi.Model.DataToko;
import com.mycompany.kedaikopiferdi.Model.ItemPesanan;
import com.mycompany.kedaikopiferdi.Model.Menu;
import com.mycompany.kedaikopiferdi.Model.Pesanan;
import com.mycompany.kedaikopiferdi.Payment.Pembayaran;
import com.mycompany.kedaikopiferdi.Payment.PembayaranQRIS;
import com.mycompany.kedaikopiferdi.Payment.PembayaranTunai;
import com.mycompany.kedaikopiferdi.View.HalamanView;
import com.mycompany.kedaikopiferdi.View.KedaiKopiView;
import com.mycompany.kedaikopiferdi.View.PembayaranView;
import com.mycompany.kedaikopiferdi.View.StrukView;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javafx.collections.ListChangeListener;
import javafx.scene.control.Alert;

/**
 * CONTROLLER HALAMAN: PEMBAYARAN dan STRUK
 * Memproses pembayaran Tunai / QRIS, membuat struk, dan menyimpannya ke file.
 */
public class PembayaranController {

    private final DataToko data;
    private final KedaiKopiView shell;
    private final PembayaranView pembayaranView;
    private final StrukView strukView;

    private String idStrukTerakhir = "";   // dipakai untuk nama file struk

    public PembayaranController(DataToko data, KedaiKopiView shell,
            PembayaranView pembayaranView, StrukView strukView) {
        this.data = data;
        this.shell = shell;
        this.pembayaranView = pembayaranView;
        this.strukView = strukView;

        aturEvent();
        perbaruiTagihan();
    }

    private void aturEvent() {
        // Halaman Pembayaran
        pembayaranView.setSaatDitampilkan(this::perbaruiTagihan);
        data.getKeranjang().addListener((ListChangeListener<ItemPesanan>) perubahan -> perbaruiTagihan());

        // Kolom uang hanya aktif untuk Tunai
        pembayaranView.getMetodeBox().setOnAction(event -> {
            boolean tunai = "Tunai".equals(pembayaranView.getMetodeBox().getValue());
            pembayaranView.getUangField().setDisable(!tunai);
            if (!tunai) {
                pembayaranView.getUangField().clear();
                pembayaranView.tandaiError(pembayaranView.getUangField(), false);
            }
            perbaruiInfoUang();
        });

        // Kolom uang hanya menerima angka, dan kembalian dihitung langsung
        pembayaranView.getUangField().textProperty().addListener((obs, lama, baru) -> {
            if (!baru.matches("\\d*")) {
                pembayaranView.getUangField().setText(lama);
                return;
            }
            pembayaranView.tandaiError(pembayaranView.getUangField(), false);
            perbaruiInfoUang();
        });

        pembayaranView.getBtnBayar().setOnAction(event -> bayar());
        pembayaranView.getUangField().setOnAction(event -> bayar());   // tekan Enter
        pembayaranView.getBtnBatal().setOnAction(event -> batalkan());

        // Halaman Struk
        strukView.getBtnSimpan().setOnAction(event -> simpanStruk());
        strukView.getBtnBersihkan().setOnAction(event -> strukView.clearStruk());
        strukView.getBtnPesananBaru().setOnAction(
                event -> shell.tampilkanHalaman(HalamanView.PEMESANAN));
    }


    // BAYAR
    private void bayar() {
        Pesanan pesanan = data.getPesananAktif();
        if (pesanan == null || data.getKeranjang().isEmpty()) {
            shell.tampilkanAlert(Alert.AlertType.WARNING, "Keranjang Kosong",
                    "Belum ada pesanan yang bisa dibayar. Pilih menu terlebih dahulu.");
            return;
        }

        try {
            String idBayar = String.format("P%03d", data.getRiwayat().size() + 1);
            double total = data.getTotal();
            double uang = 0;
            Pembayaran pembayaran;

            if ("Tunai".equals(pembayaranView.getMetodeBox().getValue())) {
                String teks = pembayaranView.getUangField().getText().trim();
                if (teks.isEmpty()) {
                    pembayaranView.tandaiError(pembayaranView.getUangField(), true);
                    shell.tampilkanAlert(Alert.AlertType.WARNING, "Uang Belum Diisi",
                            "Masukkan uang yang diterima!");
                    return;
                }
                uang = Double.parseDouble(teks);
                if (uang < total) {
                    pembayaranView.tandaiError(pembayaranView.getUangField(), true);
                    shell.tampilkanAlert(Alert.AlertType.WARNING, "Uang Kurang",
                            "Uang kurang " + Menu.formatRupiah(total - uang) + " dari total tagihan.");
                    return;
                }
                pembayaran = new PembayaranTunai(idBayar, pesanan, uang);
            } else {
                pembayaran = new PembayaranQRIS(idBayar, pesanan, "QR" + System.currentTimeMillis());
            }

            // Polymorphism: prosesPembayaran() berbeda sesuai tipe pembayaran
            if (!pembayaran.prosesPembayaran(pembayaran.getTotalBayar())) {
                shell.tampilkanAlert(Alert.AlertType.ERROR, "Pembayaran Gagal",
                        "Pembayaran gagal diproses!");
                return;
            }

            // Struk dibuat SEBELUM pesanan dikosongkan
            String struk = buatStruk(pesanan, pembayaran, uang);
            idStrukTerakhir = pesanan.getIdPesanan();
            String info = "Pembayaran " + idBayar + " berhasil!";
            if ("Tunai".equals(pembayaran.getMetode())) {
                info += " Kembalian " + Menu.formatRupiah(uang - total);
            }

            data.catatTransaksi(pembayaran.getIdPembayaran(), pembayaran.getMetode());

            strukView.setStruk(struk);
            pembayaranView.getUangField().clear();
            shell.tampilkanHalaman(HalamanView.STRUK);
            shell.setStatusSukses(info);
        } catch (IllegalStateException | IllegalArgumentException ex) {
            shell.tampilkanAlert(Alert.AlertType.WARNING, "Pembayaran Gagal", ex.getMessage());
        }
    }

    // Batalkan pesanan 
    private void batalkan() {
        if (!data.adaPesananAktif()) {
            shell.setStatusInfo("Belum ada pesanan yang dibatalkan.");
            return;
        }
        if (shell.konfirmasi("Konfirmasi", "Yakin ingin membatalkan pesanan ini?")) {
            data.batalkanPesanan();
            pembayaranView.getUangField().clear();
            shell.setStatusInfo("Pesanan dibatalkan.");
        }
    }


    // STRUK & FILE
    private String buatStruk(Pesanan pesanan, Pembayaran pembayaran, double uang) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== STRUK KEDAI KOPI FERDI ===\n");
        sb.append("ID Bayar  : ").append(pembayaran.getIdPembayaran()).append("\n");
        sb.append("ID Pesanan: ").append(pesanan.getIdPesanan()).append("\n");
        sb.append("Pelanggan : ").append(pesanan.getPelanggan().getNama()).append("\n");
        sb.append("Tanggal   : ").append(pesanan.getTanggal()).append("\n");
        sb.append("------------------------------\n");
        for (ItemPesanan item : pesanan.getDaftarItemPesanan()) {
            sb.append(item).append("\n");
        }
        sb.append("------------------------------\n");
        sb.append("Total     : ").append(Menu.formatRupiah(pembayaran.getTotalBayar())).append("\n");
        sb.append("Metode    : ").append(pembayaran.getMetode()).append("\n");
        if ("Tunai".equals(pembayaran.getMetode())) {
            sb.append("Diterima  : ").append(Menu.formatRupiah(uang)).append("\n");
            sb.append("Kembalian : ").append(Menu.formatRupiah(uang - pembayaran.getTotalBayar())).append("\n");
        }
        sb.append("Status    : Selesai\n");
        sb.append("------------------------------\n");
        sb.append("   Terima kasih sudah berkunjung\n");
        return sb.toString();
    }

    // File I/O: menulis struk ke file teks memakai character stream
    private void simpanStruk() {
        String isi = strukView.getStruk();
        if (isi == null || isi.trim().isEmpty()) {
            shell.setStatusError("Belum ada struk untuk disimpan.");
            return;
        }

        File file = new File("struk_" + idStrukTerakhir + ".txt");
        try (BufferedWriter penulis = new BufferedWriter(new FileWriter(file))) {
            penulis.write(isi);
            shell.setStatusSukses("Struk disimpan: " + file.getAbsolutePath());
        } catch (IOException ex) {
            shell.setStatusError("Gagal menyimpan struk: " + ex.getMessage());
        }
    }


    // MEMPERBARUI TAMPILAN
    private void perbaruiTagihan() {
        Pesanan pesanan = data.getPesananAktif();
        if (pesanan == null) {
            pembayaranView.tampilkanTagihan("-", "-", "0", "Rp0");
        } else {
            pembayaranView.tampilkanTagihan(
                    pesanan.getPelanggan().getNama(),
                    pesanan.getIdPesanan(),
                    String.valueOf(data.getKeranjang().size()),
                    Menu.formatRupiah(data.getTotal()));
        }
        perbaruiInfoUang();
    }

    // Menampilkan kembalian / kekurangan secara langsung saat mengetik
    private void perbaruiInfoUang() {
        if (!"Tunai".equals(pembayaranView.getMetodeBox().getValue())) {
            pembayaranView.setInfoNetral("QRIS tidak memerlukan uang tunai. Tekan Bayar Sekarang.");
            return;
        }

        String teks = pembayaranView.getUangField().getText().trim();
        if (teks.isEmpty()) {
            pembayaranView.setInfoNetral("Masukkan nominal uang diterima.");
            return;
        }

        double total = data.getTotal();
        double uang = Double.parseDouble(teks);
        if (total <= 0) {
            pembayaranView.setInfoNetral("Belum ada tagihan.");
        } else if (uang >= total) {
            pembayaranView.setInfoSukses("Kembalian: " + Menu.formatRupiah(uang - total));
        } else {
            pembayaranView.setInfoError("Uang kurang: " + Menu.formatRupiah(total - uang));
        }
    }
}
