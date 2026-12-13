/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.View;

import java.util.List;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * HALAMAN 5 - RINGKASAN PESANAN
 * Informasi pesanan yang sedang berjalan dan rincian per kategori menu.
 */
public class RingkasanView extends HalamanView {

    private final Label pelangganInfo = new Label("-");
    private final Label emailInfo = new Label("-");
    private final Label idInfo = new Label("-");
    private final Label tanggalInfo = new Label("-");
    private final Label jenisInfo = new Label("0");
    private final Label porsiInfo = new Label("0");
    private final Label statusInfo = new Label("-");
    private final Label totalLabel = new Label("Rp0");
    private final ListView<String> listRincian = new ListView<>();
    private final Button btnKeranjang = new Button("Lihat Keranjang");
    private final Button btnBayar = new Button("Lanjut ke Pembayaran");

    public RingkasanView() {
        super("Ringkasan Pesanan", "Ringkasan pesanan yang sedang berjalan sebelum dibayar.");

        // ===== Informasi pesanan =====
        VBox kartuInfo = buatKartu("INFORMASI PESANAN");

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        ColumnConstraints kolomLabel = new ColumnConstraints(130);
        ColumnConstraints kolomIsi = new ColumnConstraints();
        kolomIsi.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(kolomLabel, kolomIsi);

        tambahBarisInfo(grid, 0, "Pelanggan", pelangganInfo);
        tambahBarisInfo(grid, 1, "Email", emailInfo);
        tambahBarisInfo(grid, 2, "ID Pesanan", idInfo);
        tambahBarisInfo(grid, 3, "Tanggal", tanggalInfo);
        tambahBarisInfo(grid, 4, "Jenis Item", jenisInfo);
        tambahBarisInfo(grid, 5, "Total Porsi", porsiInfo);
        tambahBarisInfo(grid, 6, "Status", statusInfo);

        kartuInfo.getChildren().add(grid);

        // ===== Rincian per kategori + total =====
        VBox kartuRincian = buatKartu("RINCIAN PER KATEGORI");
        gayaList(listRincian, teks -> teks);
        listRincian.setMinHeight(120);
        VBox.setVgrow(listRincian, Priority.ALWAYS);

        Label labelTotal = new Label("TOTAL BAYAR");
        labelTotal.setStyle("-fx-text-fill: " + TEKS_REDUP + "; -fx-font-size: 11px; -fx-font-weight: bold;");
        totalLabel.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-size: 24px; -fx-font-weight: bold;");
        VBox kotakTotal = new VBox(2, labelTotal, totalLabel);
        kotakTotal.setStyle("-fx-background-color: #FFF1E0; -fx-background-radius: 10; -fx-padding: 10 16;");

        gayaTombolSekunder(btnKeranjang);
        gayaTombol(btnBayar, HIJAU, "#256628");
        HBox tombol = new HBox(10, btnKeranjang, btnBayar);
        HBox.setHgrow(btnKeranjang, Priority.ALWAYS);
        HBox.setHgrow(btnBayar, Priority.ALWAYS);

        kartuRincian.getChildren().addAll(listRincian, kotakTotal, tombol);

        // Susunan kartu atas-bawah
        kartuInfo.setMaxWidth(Double.MAX_VALUE);
        kartuRincian.setMaxWidth(Double.MAX_VALUE);

        VBox isi = new VBox(JARAK, kartuInfo, kartuRincian);
        VBox.setVgrow(kartuRincian, Priority.ALWAYS);

        tambah(isi);
        
//        HBox isi = new HBox(JARAK, kartuInfo, kartuRincian);
//        kartuInfo.setPrefWidth(300);
//        kartuRincian.setPrefWidth(300);
//        HBox.setHgrow(kartuInfo, Priority.ALWAYS);
//        HBox.setHgrow(kartuRincian, Priority.ALWAYS);
//        VBox.setVgrow(isi, Priority.ALWAYS);
//
//        tambah(isi);
    }

    @Override
    public String getNamaHalaman() {
        return RINGKASAN;
    }

    // ===== Dipanggil Controller =====
    public void tampilkanInfo(String pelanggan, String email, String idPesanan, String tanggal,
            String jenisItem, String totalPorsi, String status) {
        pelangganInfo.setText(pelanggan);
        emailInfo.setText(email);
        idInfo.setText(idPesanan);
        tanggalInfo.setText(tanggal);
        jenisInfo.setText(jenisItem);
        porsiInfo.setText(totalPorsi);
        statusInfo.setText(status);
    }

    public void setRincianKategori(List<String> baris) {
        listRincian.getItems().setAll(baris);
    }

    public void setTotal(String total) {
        totalLabel.setText(total);
    }

    public Button getBtnKeranjang() {
        return btnKeranjang;
    }

    public Button getBtnBayar() {
        return btnBayar;
    }
}
