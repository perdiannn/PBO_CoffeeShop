/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.View;

import java.util.List;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * HALAMAN 1 - DASHBOARD
 * Ringkasan aktivitas toko: statistik utama, menu terlaris, transaksi terakhir.
 */
public class DashboardView extends HalamanView {

    private final Label lblPendapatan = new Label("Rp0");
    private final Label lblTransaksi = new Label("0");
    private final Label lblPelanggan = new Label("0");
    private final Label lblMenu = new Label("0");
    private final ListView<String> listTerlaris = new ListView<>();
    private final ListView<String> listTerakhir = new ListView<>();

    public DashboardView() {
        super("Dashboard", "Ringkasan aktivitas Kedai Kopi Ferdi secara keseluruhan.");

        // Baris statistik
        HBox barisStat = new HBox(JARAK,
                buatKartuStat("TOTAL PENDAPATAN", lblPendapatan, KARAMEL),
                buatKartuStat("JUMLAH TRANSAKSI", lblTransaksi, COKLAT),
                buatKartuStat("JUMLAH PELANGGAN", lblPelanggan, HIJAU),
                buatKartuStat("JUMLAH MENU", lblMenu, COKLAT_TUA));

        // Menu terlaris 
        VBox kartuTerlaris = buatKartu("MENU TERLARIS");
        gayaList(listTerlaris, teks -> teks);
        listTerlaris.setMinHeight(150);
        VBox.setVgrow(listTerlaris, Priority.ALWAYS);
        kartuTerlaris.getChildren().add(listTerlaris);

        // Transaksi terakhir 
        VBox kartuTerakhir = buatKartu("TRANSAKSI TERAKHIR");
        gayaList(listTerakhir, teks -> teks);
        listTerakhir.setMinHeight(150);
        VBox.setVgrow(listTerakhir, Priority.ALWAYS);
        kartuTerakhir.getChildren().add(listTerakhir);

        // Panduan
        VBox kartuPanduan = buatKartu("ALUR PEMESANAN");
        Label panduan = new Label(
                "1. Data Pelanggan\n    Tambah atau pilih pelanggan\n\n"
                + "2. Pilih Menu\n    Pilih pelanggan, menu, jumlah\n\n"
                + "3. Ringkasan & Keranjang\n    Periksa isi pesanan\n\n"
                + "4. Pembayaran\n    Tunai atau QRIS\n\n"
                + "5. Struk\n    Simpan struk ke file");
        panduan.setWrapText(true);
        panduan.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-line-spacing: 2;");
        kartuPanduan.getChildren().add(panduan);

        HBox barisBawah = new HBox(JARAK, kartuTerlaris, kartuTerakhir, kartuPanduan);
        for (VBox kartu : new VBox[]{kartuTerlaris, kartuTerakhir, kartuPanduan}) {
            kartu.setPrefWidth(280);
            HBox.setHgrow(kartu, Priority.ALWAYS);
        }
        VBox.setVgrow(barisBawah, Priority.ALWAYS);

        tambah(barisStat, barisBawah);
    }

    // Kartu statistik: garis warna di atas, judul kecil, angka besar
    private VBox buatKartuStat(String judul, Label nilai, String warnaAksen) {
        Region aksen = new Region();
        aksen.setMinHeight(4);
        aksen.setPrefHeight(4);
        aksen.setMaxHeight(4);
        aksen.setStyle("-fx-background-color: " + warnaAksen + "; -fx-background-radius: 4;");

        Label lblJudul = new Label(judul);
        lblJudul.setStyle("-fx-text-fill: " + TEKS_REDUP + "; -fx-font-size: 11px; -fx-font-weight: bold;");
        nilai.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-size: 26px; -fx-font-weight: bold;");

        VBox kartu = new VBox(8, aksen, lblJudul, nilai);
        kartu.setPadding(new Insets(16, 18, 16, 18));
        kartu.setPrefWidth(200);
        kartu.setMaxWidth(Double.MAX_VALUE);
        kartu.setStyle("-fx-background-color: white; -fx-background-radius: 14; "
                + "-fx-border-color: " + GARIS + "; -fx-border-radius: 14; "
                + "-fx-effect: dropshadow(gaussian, rgba(62,39,35,0.10), 10, 0, 0, 3);");
        HBox.setHgrow(kartu, Priority.ALWAYS);
        return kartu;
    }

    @Override
    public String getNamaHalaman() {
        return DASHBOARD;
    }

    // ===== Dipanggil Controller =====
    public void setStatistik(String pendapatan, String transaksi, String pelanggan, String menu) {
        lblPendapatan.setText(pendapatan);
        lblTransaksi.setText(transaksi);
        lblPelanggan.setText(pelanggan);
        lblMenu.setText(menu);
    }

    public void setMenuTerlaris(List<String> baris) {
        listTerlaris.getItems().setAll(baris);
    }

    public void setTransaksiTerakhir(List<String> baris) {
        listTerakhir.getItems().setAll(baris);
    }
}
