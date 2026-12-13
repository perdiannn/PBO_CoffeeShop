/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.Controller;

import com.mycompany.kedaikopiferdi.Model.DataToko;
import com.mycompany.kedaikopiferdi.View.DashboardView;
import com.mycompany.kedaikopiferdi.View.HalamanView;
import com.mycompany.kedaikopiferdi.View.KedaiKopiView;
import com.mycompany.kedaikopiferdi.View.KelolaMenuView;
import com.mycompany.kedaikopiferdi.View.KeranjangView;
import com.mycompany.kedaikopiferdi.View.LaporanView;
import com.mycompany.kedaikopiferdi.View.PelangganView;
import com.mycompany.kedaikopiferdi.View.PembayaranView;
import com.mycompany.kedaikopiferdi.View.PemesananView;
import com.mycompany.kedaikopiferdi.View.RingkasanView;
import com.mycompany.kedaikopiferdi.View.RiwayatView;
import com.mycompany.kedaikopiferdi.View.StrukView;

/**
 * CONTROLLER UTAMA (perakit)
 * Membuat data bersama (Model), membuat 10 halaman (View), mendaftarkannya ke menu
 * navigasi, lalu menghubungkan tiap halaman dengan controller-nya masing-masing.
 *
 * Pembagian controller:
 *  - PelangganController  : Data Pelanggan
 *  - KelolaMenuController : Kelola Menu
 *  - PemesananController  : Pilih Menu, Ringkasan Pesanan, Keranjang
 *  - PembayaranController : Pembayaran, Struk
 *  - LaporanController    : Dashboard, Riwayat Transaksi, Laporan Penjualan
 */
public class KedaiKopiController {

    private final DataToko data = new DataToko();   // Model: data yang dipakai bersama

    public KedaiKopiController(KedaiKopiView shell) {

        // ===== Membuat 10 halaman (View) =====
        DashboardView dashboardView = new DashboardView();
        PelangganView pelangganView = new PelangganView();
        KelolaMenuView kelolaMenuView = new KelolaMenuView();
        PemesananView pemesananView = new PemesananView();
        RingkasanView ringkasanView = new RingkasanView();
        KeranjangView keranjangView = new KeranjangView();
        PembayaranView pembayaranView = new PembayaranView();
        StrukView strukView = new StrukView();
        RiwayatView riwayatView = new RiwayatView();
        LaporanView laporanView = new LaporanView();

        // ===== Mendaftarkan ke menu navigasi =====
        shell.tambahSeksi("BERANDA");
        shell.tambahHalaman(dashboardView);

        shell.tambahSeksi("OPERASIONAL");
        shell.tambahHalaman(pelangganView);
        shell.tambahHalaman(kelolaMenuView);

        shell.tambahSeksi("TRANSAKSI");
        shell.tambahHalaman(pemesananView);
        shell.tambahHalaman(ringkasanView);
        shell.tambahHalaman(keranjangView);
        shell.tambahHalaman(pembayaranView);
        shell.tambahHalaman(strukView);

        shell.tambahSeksi("LAPORAN");
        shell.tambahHalaman(riwayatView);
        shell.tambahHalaman(laporanView);

        // Menghubungkan halaman dengan controller 
        new PelangganController(data, shell, pelangganView);
        new KelolaMenuController(data, shell, kelolaMenuView);
        new PemesananController(data, shell, pemesananView, ringkasanView, keranjangView);
        new PembayaranController(data, shell, pembayaranView, strukView);
        new LaporanController(data, shell, dashboardView, riwayatView, laporanView);

        shell.tampilkanHalaman(HalamanView.DASHBOARD);
    }
}



//import com.mycompany.kedaikopiferdi.Model.*;
//import com.mycompany.kedaikopiferdi.Payment.*;
//import com.mycompany.kedaikopiferdi.View.KedaiKopiView;
//import java.time.LocalDate;
//import javafx.beans.binding.Bindings;
//import javafx.collections.FXCollections;
//import javafx.collections.ObservableList;
//import javafx.scene.control.Alert;
//
///**
// * CONTROLLER (MVC)
// * Menghubungkan View dengan Model.
// * - Menerima permintaan dari View (tambah item, bayar, batal)
// * - Memvalidasi data dan memproses lewat class Model
// * - Mengembalikan hasil ke View (tidak menyentuh komponen tampilan sama sekali)
// */
//public class KedaiKopiController {
//    private final KedaiKopiView view;
//    // Data yang dikelola Controller (objek dari package Model)
//    private Pesanan pesananAktif;
//    private Pelanggan pelangganTersimpan; // hanya disimpan selama aplikasi berjalan
//    private int nomorTransaksi = 1;
//    private final ObservableList<ItemPesanan> itemKeranjang = FXCollections.observableArrayList();
//    private final ObservableList<Menu> daftarMenu = FXCollections.observableArrayList();
//
//    public KedaiKopiController(KedaiKopiView view) {
//        this.view = view;
//
//        isiDaftarMenu();
//        view.setDaftarMenu(daftarMenu);
//        view.setItemKeranjang(itemKeranjang);
//        
//        aturEvent();
//        view.aturTombolPelanggan(false, false);
//        perbaruiRingkasan();
//    }
//
//    // Data menu
//    private void isiDaftarMenu() {
//        daftarMenu.add(new Minuman("M001", "Latte", 18000, "Espresso dengan susu", "Large", "Dingin"));
//        daftarMenu.add(new Minuman("M002", "Cappuccino", 22000, "Espresso dengan foam susu", "Normal", "Panas"));
//        daftarMenu.add(new Minuman("M003", "Americano", 15000, "Espresso dengan air panas", "Large", "Dingin"));
//        daftarMenu.add(new Minuman("M004", "Air Mineral", 10000, "Air mineral", "Normal", "Dingin"));
//        daftarMenu.add(new Minuman("M005", "Matcha Latte", 24000, "Teh matcha dengan susu creamy", "Large", "Dingin"));
//        daftarMenu.add(new Minuman("M006", "Chocolate", 20000, "Minuman coklat hangat yang lezat", "Normal", "Panas"));
//        daftarMenu.add(new Minuman("M007", "Mont Blanc", 28000, "Minuman kopi dengan perpaduan espresso dan cream chestnut yang lembut", "Normal", "Dingin"));
//        daftarMenu.add(new Makanan("F001", "Sandwich Telur", 20000, "Roti isi telur dan sayuran"));
//        daftarMenu.add(new Makanan("F002", "Nasi Goreng Ayam", 28000, "Nasi goreng dengan ayam"));
//        daftarMenu.add(new Makanan("F003", "Ayam Karage", 26000, "Ayam goreng tepung renyah"));
//        daftarMenu.add(new Makanan("F004", "Chicken Katsu", 30000, "Ayam katsu dengan nasi dan saus"));
//        daftarMenu.add(new Snack("S001", "Mix Platter", 32000, "Beragam camilan"));
//        daftarMenu.add(new Snack("S002", "Pisang Goreng Coklat", 15000, "Pisang goreng topping coklat"));
//        daftarMenu.add(new Snack("S003", "Cheese Cake", 28000, "Cheesecake lembut dan creamy"));
//        daftarMenu.add(new Snack("S004", "French Fries", 16000, "Kentang goreng renyah dengan bumbu"));
//    }
//
//    // ===== Aturan validasi =====
//    // Nama: hanya huruf dan spasi
//    public static boolean namaValid(String nama) {
//        return nama.matches("[A-Za-z ]{2,}");
//    }
//
//    // Email: format sederhana nama@domain.com
//    public static boolean emailValid(String email) {
//        return email.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.-]+$");
//    }
//
//    // =====================================================================
//    //                    MENGATUR EVENT HANDLING
//    // =====================================================================
//    private void aturEvent() {
//
//        // Pengelolaan data pelanggan
//        view.getBtnSimpanPelanggan().setOnAction(event -> simpanDataPelanggan());
//        view.getBtnResetPelanggan().setOnAction(event -> resetFormPelanggan());
//        view.getBtnHapusPelanggan().setOnAction(event -> hapusDataPelanggan());
//        
//        // Validasi real-time: border merah saat isi tidak valid
//        view.getNamaField().textProperty().addListener((obs, lama, baru) ->
//                view.tandaiError(view.getNamaField(), !baru.trim().isEmpty() && !namaValid(baru.trim())));
//        view.getEmailField().textProperty().addListener((obs, lama, baru) ->
//                view.tandaiError(view.getEmailField(), !baru.trim().isEmpty() && !emailValid(baru.trim())));
//
//        // Tambah item: lewat tombol atau klik dua kali pada menu
//        view.getBtnTambah().setOnAction(event -> tambahItem());
//        view.getListMenu().setOnMouseClicked(event -> {
//            if (event.getClickCount() == 2) {
//                tambahItem();
//            }
//        });
//
//        // Hapus item: tombol aktif hanya jika ada item terpilih
//        view.getBtnHapus().setOnAction(event -> hapusItem());
//        view.getListKeranjang().getSelectionModel().selectedItemProperty().addListener(
//                (obs, lama, baru) -> view.getBtnHapus().setDisable(baru == null));
//
//        // Metode pembayaran: kolom uang hanya aktif untuk Tunai
//        view.getMetodeBox().setOnAction(event -> {
//            boolean tunai = "Tunai".equals(view.getMetodeBox().getValue());
//            view.getUangField().setDisable(!tunai);
//            if (!tunai) {
//                view.getUangField().clear();
//                view.tandaiError(view.getUangField(), false);
//            }
//        });
//
//        // Kolom uang: hanya menerima angka
//        view.getUangField().textProperty().addListener((obs, lama, baru) -> {
//            if (!baru.matches("\\d*")) {
//                view.getUangField().setText(lama);
//            } else {
//                view.tandaiError(view.getUangField(), false);
//            }
//        });
//
//        // Bayar: lewat tombol atau tekan Enter di kolom uang
//        view.getBtnBayar().setOnAction(event -> bayar());
//        view.getUangField().setOnAction(event -> bayar());
//        // Tombol Bayar nonaktif selama keranjang kosong
//        view.getBtnBayar().disableProperty().bind(Bindings.isEmpty(itemKeranjang));
//
//        // Batalkan pesanan & bersihkan struk
//        view.getBtnBatal().setOnAction(event -> batalkan());
//        view.getBtnBersihkan().setOnAction(event -> view.clearStruk());
//    }
//
//    // =====================================================================
//    //                          AKSI (HANDLER)
//    // =====================================================================
//
//    // ----- Simpan data pelanggan -----
//    private void simpanDataPelanggan() {
//        if (pesananAktif != null) {
//            view.setStatusError("Data pelanggan tidak dapat diubah selama pesanan berlangsung.");
//            return;
//        }
//        if (pelangganTersimpan != null) {
//            view.setStatusInfo("Data pelanggan sudah tersimpan.");
//            return;
//        }
//
//        String nama = view.getNamaField().getText().trim();
//        String email = view.getEmailField().getText().trim();
//        boolean namaOk = namaValid(nama);
//        boolean emailOk = emailValid(email);
//        view.tandaiError(view.getNamaField(), !namaOk);
//        view.tandaiError(view.getEmailField(), !emailOk);
//
//        if (!namaOk) {
//            view.setStatusError("Masukkan Nama dan Email terlebih dahulu sebelum disimpan.");
//            return;
//        }
//        if (!emailOk) {
//            view.setStatusError("Format email tidak valid (contoh: nama@gmail.com).");
//            return;
//        }
//
//        String no = String.format("%03d", nomorTransaksi);
//        pelangganTersimpan = new Pelanggan("C" + no, nama, email);
//        view.kunciDataPelanggan(true);
//        view.aturTombolPelanggan(true, false);
//        view.setStatusSukses("Data pelanggan berhasil disimpan.");
//    }
//
//    // ----- Reset form sebelum data disimpan -----
//    private void resetFormPelanggan() {
//        if (pesananAktif != null || pelangganTersimpan != null) {
//            view.setStatusInfo("Hapus data pelanggan terlebih dahulu jika ingin menggantinya.");
//            return;
//        }
//        view.kosongkanDataPelanggan();
//        view.setStatusInfo("Form data pelanggan berhasil dikosongkan.");
//    }
//
//    // ----- Hapus data pelanggan yang tersimpan -----
//    private void hapusDataPelanggan() {
//        if (pesananAktif != null) {
//            view.setStatusError("Data pelanggan tidak dapat dihapus selama pesanan berlangsung.");
//            return;
//        }
//        if (pelangganTersimpan == null) {
//            view.setStatusInfo("Belum ada data pelanggan yang tersimpan.");
//            return;
//        }
//
//        if (view.konfirmasi("Hapus Data Pelanggan",
//                "Yakin ingin menghapus data pelanggan yang tersimpan?")) {
//            pelangganTersimpan = null;
//            view.kosongkanDataPelanggan();
//            view.aturTombolPelanggan(false, false);
//            view.setStatusSukses("Data pelanggan berhasil dihapus.");
//        }
//    }
//    
//    // ----- Tambah item ke keranjang -----
//    private void tambahItem() {
//        view.setStatusInfo("");
//
//        String nama = view.getNamaField().getText().trim();
//        String email = view.getEmailField().getText().trim();
//
//        // Data pelanggan hanya divalidasi saat pesanan pertama dibuat
//        // Data pelanggan harus sudah disimpan sebelum menu ditambahkan.
//        if (pelangganTersimpan == null) {
//            view.setStatusError("Simpan data pelanggan terlebih dahulu!");
//            return;
//        }
//        if (pesananAktif == null) {
//            boolean namaOk = namaValid(nama);
//            boolean emailOk = emailValid(email);
//            view.tandaiError(view.getNamaField(), !namaOk);
//            view.tandaiError(view.getEmailField(), !emailOk);
//
//            if (!namaOk) {
//                view.setStatusError("Masukkan Nama dan Email terlebih dahulu!");
//                return;
//            }
//            if (!emailOk) {
//                view.setStatusError("Format email tidak valid (contoh: nama@gmail.com)");
//                return;
//            }
//        }
//
//        Menu menu = view.getListMenu().getSelectionModel().getSelectedItem();
//        if (menu == null) {
//            view.setStatusError("Pilih menu terlebih dahulu!");
//            return;
//        }
//
//        try {
//            // Dibuat lebih dulu: jika jumlah tidak valid, exception dari ItemPesanan
//            // dilempar sebelum pesanan dibuat
//            ItemPesanan item = new ItemPesanan(menu,
//                    view.getJumlahSpinner().getValue(),
//                    view.getCatatanField().getText().trim());
//
//            if (pesananAktif == null) {
//                String no = String.format("%03d", nomorTransaksi);
//                Pelanggan pelanggan = new Pelanggan("C" + no, nama, email);
//                pesananAktif = pelanggan.buatPesanan("OR" + no, LocalDate.now().toString());
//                view.kunciDataPelanggan(true);   // data pelanggan dikunci selama pesanan berjalan
//                view.aturTombolPelanggan(true, true);
//            }
//
//            pesananAktif.tambahItem(item);
//            itemKeranjang.add(item);
//            view.getCatatanField().clear();
//            perbaruiRingkasan();
//            view.setStatusSukses(item.getJumlah() + "x " + menu.getNamaMenu() + " ditambahkan ke keranjang.");
//        } catch (IllegalArgumentException ex) {
//            view.setStatusError(ex.getMessage());   // exception dari class Model
//        }
//    }
//
//    // ----- Hapus item dari keranjang -----
//    private void hapusItem() {
//        ItemPesanan dipilih = view.getListKeranjang()
//            .getSelectionModel().getSelectedItem();
//
//        if (pesananAktif == null || dipilih == null) {
//            view.setStatusError("Pilih item keranjang yang ingin dihapus!");
//            return;
//        }
//
//        String namaMenu = dipilih.getMenu().getNamaMenu();
//
//        pesananAktif.hapusItem(dipilih);
//        itemKeranjang.remove(dipilih);
//
//        perbaruiRingkasan();
//
//        view.setStatusInfo(
//            namaMenu + " berhasil dihapus dari keranjang."
//        );
//    }
//
//    // ----- Bayar -----
//    private void bayar() {
//        if (pesananAktif == null || itemKeranjang.isEmpty()) {
//            view.tampilkanAlert(Alert.AlertType.WARNING, "Keranjang Kosong", "Keranjang masih kosong!");
//            return;
//        }
//
//        try {
//            String no = String.format("%03d", nomorTransaksi);
//            double total = pesananAktif.hitungTotal();
//            Pembayaran pembayaran;
//            double uangDiterima = 0;
//            double kembalian = 0;
////            String info = "Pembayaran berhasil!";
//
//            if ("Tunai".equals(view.getMetodeBox().getValue())) {
//                String teks = view.getUangField().getText().trim();
//                if (teks.isEmpty()) {
//                    view.tandaiError(view.getUangField(), true);
//                    view.tampilkanAlert(Alert.AlertType.WARNING, "Uang Belum Diisi",
//                            "Masukkan uang yang diterima!");
//                    return;
//                }
//
//                double uang;
//                try {
//                    uang = Double.parseDouble(teks);
//                } catch (NumberFormatException ex) {
//                    view.tandaiError(view.getUangField(), true);
//                    view.tampilkanAlert(Alert.AlertType.WARNING, "Uang Tidak Valid",
//                            "Uang diterima harus berupa angka!");
//                    return;
//                }
//
//                if (uang < total) {
//                    view.tandaiError(view.getUangField(), true);
//                    view.tampilkanAlert(Alert.AlertType.WARNING, "Uang Kurang",
//                            "Uang kurang " + Menu.formatRupiah(total - uang) + " dari total tagihan.");
//                    return;
//                }
//
//                uangDiterima = uang;
//                kembalian = uang - total;
//                pembayaran = new PembayaranTunai("P" + no, pesananAktif, uang);
//            } else {
//                pembayaran = new PembayaranQRIS("P" + no, pesananAktif, "QR" + System.currentTimeMillis());
//            }
//
//            // Polymorphism: prosesPembayaran() berbeda sesuai tipe pembayaran
//            if (!pembayaran.prosesPembayaran(pembayaran.getTotalBayar())) {
//                view.tampilkanAlert(Alert.AlertType.ERROR, "Pembayaran Gagal",
//                        "Pembayaran gagal diproses!");
//                return;
//            }
//
//            pesananAktif.updateStatus("selesai");
//            view.setStruk(buatStruk(pembayaran, uangDiterima, kembalian));
////            view.setStruk(buatStruk(pembayaran, uangDiterima, kembalian));
//            nomorTransaksi++;
//            resetPesanan();
//            view.setStatusSukses("Pembayaran Berhasil!");
//        } catch (IllegalStateException | IllegalArgumentException ex) {
//            view.tampilkanAlert(Alert.AlertType.WARNING, "Pembayaran Gagal", ex.getMessage());
//        }
//    }
//
//    // ----- Batalkan pesanan -----
//    private void batalkan() {
//        if (pesananAktif == null) {
//            view.setStatusInfo("Belum ada pesanan yang dibatalkan.");
//            return;
//        }
//        if (view.konfirmasi("Konfirmasi", "Yakin ingin membatalkan pesanan ini?")) {
//            resetPesanan();
//            view.clearStruk();
//            view.setStatusInfo("Pesanan dibatalkan.");
//        }
//    }
//
//    // =====================================================================
//    //                            METODE BANTU
//    // =====================================================================
//
//    // Mengembalikan data dan form ke kondisi awal untuk pelanggan berikutnya
//    private void resetPesanan() {
//        pesananAktif = null;
//        pelangganTersimpan = null;
//        itemKeranjang.clear();
//        view.kosongkanForm();
//        view.aturTombolPelanggan(false, false);
//        perbaruiRingkasan();
//    }
//
//    // Memperbarui kartu ringkasan pesanan di View
//    private void perbaruiRingkasan() {
//        String pelanggan = (pesananAktif == null) ? "-" : pesananAktif.getPelanggan().getNama();
//        String id = (pesananAktif == null) ? "-" : pesananAktif.getIdPesanan();
//        String status = (pesananAktif == null) ? "-" : pesananAktif.getStatus();
//        double total = (pesananAktif == null) ? 0 : pesananAktif.hitungTotal();
//
//        view.tampilkanRingkasan(pelanggan, id, status, itemKeranjang.size(), Menu.formatRupiah(total));
//    }
//
//    // Menyusun teks struk dari data Model
//    private String buatStruk(Pembayaran pembayaran,
//        double uangDiterima,
//        double kembalian) {
//
//    StringBuilder sb = new StringBuilder();
//        sb.append("=== STRUK KEDAI KOPI FERDI ===\n");
//        sb.append("Pelanggan : ").append(pesananAktif.getPelanggan().getNama()).append("\n");
//        sb.append("ID Pesanan: ").append(pesananAktif.getIdPesanan()).append("\n");
//        sb.append("Tanggal   : ").append(pesananAktif.getTanggal()).append("\n");
//        sb.append("------------------------------\n");
//
//        for (ItemPesanan item : pesananAktif.getDaftarItemPesanan()) {
//            sb.append(item).append("\n");
//        }
//
//        sb.append("------------------------------\n");
//        sb.append("Total         : ")
//                .append(Menu.formatRupiah(pembayaran.getTotalBayar())).append("\n");
//
//        // Detail uang hanya ditampilkan untuk pembayaran tunai
//        if ("Tunai".equals(pembayaran.getMetode())) {
//            sb.append("Uang Diterima : ")
//                    .append(Menu.formatRupiah(uangDiterima)).append("\n");
//
//            sb.append("Kembalian     : ")
//                    .append(Menu.formatRupiah(kembalian)).append("\n");
//        }
//
//        sb.append("Metode        : ").append(pembayaran.getMetode()).append("\n");
//        sb.append("Status        : ").append(pesananAktif.getStatus()).append("\n");
//        sb.append("==============================\n");
//        sb.append("       Terima Kasih!");
//
//        return sb.toString();
//    }
//}
