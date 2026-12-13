/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.Controller;

import com.mycompany.kedaikopiferdi.Model.DataToko;
import com.mycompany.kedaikopiferdi.Model.ItemPesanan;
import com.mycompany.kedaikopiferdi.Model.Menu;
import com.mycompany.kedaikopiferdi.Model.Transaksi;
import com.mycompany.kedaikopiferdi.View.DashboardView;
import com.mycompany.kedaikopiferdi.View.KedaiKopiView;
import com.mycompany.kedaikopiferdi.View.LaporanView;
import com.mycompany.kedaikopiferdi.View.RiwayatView;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javafx.collections.ListChangeListener;
import javafx.collections.transformation.FilteredList;

/**
 * CONTROLLER HALAMAN: DASHBOARD, RIWAYAT TRANSAKSI, LAPORAN PENJUALAN
 * Ketiganya hanya membaca data transaksi lalu menampilkannya.
 */
public class LaporanController {

    private final DataToko data;
    private final KedaiKopiView shell;
    private final DashboardView dashboardView;
    private final RiwayatView riwayatView;
    private final LaporanView laporanView;

    // FilteredList: daftar transaksi yang sudah difilter (metode dan nama pelanggan)
    private final FilteredList<Transaksi> terfilter;

    public LaporanController(DataToko data, KedaiKopiView shell, DashboardView dashboardView,
            RiwayatView riwayatView, LaporanView laporanView) {
        this.data = data;
        this.shell = shell;
        this.dashboardView = dashboardView;
        this.riwayatView = riwayatView;
        this.laporanView = laporanView;

        this.terfilter = new FilteredList<>(data.getRiwayat(), transaksi -> true);
        riwayatView.setItems(terfilter);

        aturEvent();
        perbaruiSemua();
    }

    private void aturEvent() {
        // Halaman diperbarui setiap kali dibuka
        dashboardView.setSaatDitampilkan(this::perbaruiSemua);
        riwayatView.setSaatDitampilkan(this::perbaruiSemua);
        laporanView.setSaatDitampilkan(this::perbaruiSemua);

        // ... dan setiap kali ada transaksi baru
        data.getRiwayat().addListener((ListChangeListener<Transaksi>) perubahan -> perbaruiSemua());

        // Filter riwayat
        riwayatView.getCbFilter().setOnAction(event -> terapkanFilter());
        riwayatView.getCariField().textProperty().addListener((obs, lama, baru) -> terapkanFilter());

        // Klik baris -> tampilkan rincian
        riwayatView.getTabel().getSelectionModel().selectedItemProperty().addListener(
                (obs, lama, baru) -> tampilkanDetail(baru));

        laporanView.getBtnSimpan().setOnAction(event -> simpanLaporan());
    }


    // RIWAYAT
    private void terapkanFilter() {
        String metode = riwayatView.getCbFilter().getValue();
        String cari = riwayatView.getCariField().getText().trim().toLowerCase();

        terfilter.setPredicate(transaksi
                -> (metode == null || "Semua".equals(metode) || transaksi.getMetode().equals(metode))
                && (cari.isEmpty() || transaksi.getNamaPelanggan().toLowerCase().contains(cari)));
        perbaruiInfoRiwayat();
    }

    private void perbaruiInfoRiwayat() {
        double total = 0;
        for (Transaksi transaksi : terfilter) {
            total += transaksi.getTotal();
        }
        riwayatView.setInfo(terfilter.size() + " transaksi ditampilkan  |  Total "
                + Menu.formatRupiah(total));
    }

    private void tampilkanDetail(Transaksi transaksi) {
        List<String> baris = new ArrayList<>();
        if (transaksi == null) {
            baris.add("Pilih transaksi pada tabel.");
        } else {
            baris.add(transaksi.getIdPesanan() + " - " + transaksi.getNamaPelanggan());
            for (ItemPesanan item : transaksi.getPesanan().getDaftarItemPesanan()) {
                baris.add(item.getJumlah() + "x " + item.getMenu().getNamaMenu()
                        + " = " + Menu.formatRupiah(item.subtotal()));
            }
            baris.add("Total (" + transaksi.getMetode() + ") = " + Menu.formatRupiah(transaksi.getTotal()));
        }
        riwayatView.setDetail(baris);
    }


    // DASHBOARD & LAPORAN
    private void perbaruiSemua() {
        perbaruiDashboard();
        perbaruiLaporan();
        perbaruiInfoRiwayat();
        if (riwayatView.getTabel().getSelectionModel().getSelectedItem() == null) {
            tampilkanDetail(null);
        }
    }

    private void perbaruiDashboard() {
        dashboardView.setStatistik(
                Menu.formatRupiah(data.totalPendapatan()),
                String.valueOf(data.getRiwayat().size()),
                String.valueOf(data.getDaftarPelanggan().size()),
                String.valueOf(data.getDaftarMenu().size()));

        // Menu terlaris (5 teratas)
        List<String> terlaris = new ArrayList<>();
        int nomor = 1;
        for (Map.Entry<String, Integer> entri : data.porsiTerjualPerMenu().entrySet()) {
            if (nomor > 5) {
                break;
            }
            terlaris.add(nomor + ". " + entri.getKey() + "  -  " + entri.getValue() + " porsi");
            nomor++;
        }
        if (terlaris.isEmpty()) {
            terlaris.add("Belum ada transaksi.");
        }
        dashboardView.setMenuTerlaris(terlaris);

        // Transaksi terakhir (5 terbaru)
        List<String> terakhir = new ArrayList<>();
        for (int i = data.getRiwayat().size() - 1; i >= 0 && terakhir.size() < 5; i--) {
            Transaksi t = data.getRiwayat().get(i);
            terakhir.add(t.getIdPembayaran() + "  |  " + t.getNamaPelanggan() + "  |  "
                    + t.getMetode() + "  |  " + Menu.formatRupiah(t.getTotal()));
        }
        if (terakhir.isEmpty()) {
            terakhir.add("Belum ada transaksi.");
        }
        dashboardView.setTransaksiTerakhir(terakhir);
    }

    private void perbaruiLaporan() {
        int jumlah = data.getRiwayat().size();
        double total = data.totalPendapatan();
        double rataRata = (jumlah == 0) ? 0 : total / jumlah;

        laporanView.setRingkasan(
                Menu.formatRupiah(total),
                String.valueOf(jumlah),
                String.valueOf(data.totalPorsiTerjual()),
                Menu.formatRupiah(rataRata));
        laporanView.setRincian(buatBarisRincian());

        // Grafik: 6 menu terlaris
        Map<String, Integer> grafik = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entri : data.porsiTerjualPerMenu().entrySet()) {
            if (grafik.size() >= 6) {
                break;
            }
            grafik.put(entri.getKey(), entri.getValue());
        }
        laporanView.setDataGrafik(grafik);
    }

    // Rincian pendapatan per metode dan per kategori
    private List<String> buatBarisRincian() {
        List<String> baris = new ArrayList<>();

        baris.add("Per metode pembayaran:");
        for (Map.Entry<String, Double> entri : data.pendapatanPerMetode().entrySet()) {
            baris.add("   " + entri.getKey() + "  -  " + Menu.formatRupiah(entri.getValue()));
        }
        baris.add("Per kategori menu:");
        for (Map.Entry<String, Double> entri : data.pendapatanPerKategori().entrySet()) {
            baris.add("   " + entri.getKey() + "  -  " + Menu.formatRupiah(entri.getValue()));
        }
        return baris;
    }

    // File I/O: menulis laporan penjualan ke file teks
    private void simpanLaporan() {
        File file = new File("laporan_penjualan.txt");
        try (BufferedWriter penulis = new BufferedWriter(new FileWriter(file))) {
            penulis.write("LAPORAN PENJUALAN KEDAI KOPI FERDI");
            penulis.newLine();
            penulis.write("==================================");
            penulis.newLine();
            penulis.write("Total pendapatan  : " + Menu.formatRupiah(data.totalPendapatan()));
            penulis.newLine();
            penulis.write("Jumlah transaksi  : " + data.getRiwayat().size());
            penulis.newLine();
            penulis.write("Total porsi       : " + data.totalPorsiTerjual());
            penulis.newLine();
            penulis.newLine();

            for (String baris : buatBarisRincian()) {
                penulis.write(baris);
                penulis.newLine();
            }

            penulis.newLine();
            penulis.write("Menu terlaris:");
            penulis.newLine();
            int nomor = 1;
            for (Map.Entry<String, Integer> entri : data.porsiTerjualPerMenu().entrySet()) {
                penulis.write("   " + nomor + ". " + entri.getKey() + " - " + entri.getValue() + " porsi");
                penulis.newLine();
                nomor++;
            }
            shell.setStatusSukses("Laporan disimpan: " + file.getAbsolutePath());
        } catch (IOException ex) {
            shell.setStatusError("Gagal menyimpan laporan: " + ex.getMessage());
        }
    }
}
