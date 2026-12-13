/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.View;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * HALAMAN 7 - PEMBAYARAN
 * Rincian tagihan, pilihan metode (Tunai / QRIS), input uang, dan tombol bayar.
 */
public class PembayaranView extends HalamanView {

    private final Label pelangganInfo = new Label("-");
    private final Label idInfo = new Label("-");
    private final Label itemInfo = new Label("0");
    private final Label totalLabel = new Label("Rp0");

    private final ComboBox<String> metodeBox = new ComboBox<>();
    private final TextField uangField = new TextField();
    private final Label lblInfoUang = new Label();
    private final Button btnBayar = new Button("Bayar Sekarang");
    private final Button btnBatal = new Button("Batalkan Pesanan");

    public PembayaranView() {
        super("Pembayaran", "Pilih metode pembayaran Tunai atau QRIS, lalu selesaikan pembayaran.");

        // Tagihan 
        VBox kartuTagihan = buatKartu("TAGIHAN");

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        ColumnConstraints kolomLabel = new ColumnConstraints(110);
        ColumnConstraints kolomIsi = new ColumnConstraints();
        kolomIsi.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(kolomLabel, kolomIsi);
        tambahBarisInfo(grid, 0, "Pelanggan", pelangganInfo);
        tambahBarisInfo(grid, 1, "ID Pesanan", idInfo);
        tambahBarisInfo(grid, 2, "Jenis Item", itemInfo);

        Label labelTotal = new Label("TOTAL TAGIHAN");
        labelTotal.setStyle("-fx-text-fill: " + TEKS_REDUP + "; -fx-font-size: 11px; -fx-font-weight: bold;");
        totalLabel.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-size: 30px; -fx-font-weight: bold;");
        VBox kotakTotal = new VBox(2, labelTotal, totalLabel);
        kotakTotal.setStyle("-fx-background-color: #FFF1E0; -fx-background-radius: 10; -fx-padding: 14 18;");

        kartuTagihan.getChildren().addAll(grid, kotakTotal);

        // Metode Pembayaran
        VBox kartuMetode = buatKartu("METODE PEMBAYARAN");

        metodeBox.getItems().addAll("Tunai", "QRIS");
        metodeBox.setValue("Tunai");
        aturGayaInput(metodeBox);

        uangField.setPromptText("Nominal uang diterima");
        aturGayaInput(uangField);

        GridPane form = buatGridForm(LEBAR_LABEL);
        form.addRow(0, labelForm("Metode"), metodeBox);
        form.addRow(1, labelForm("Uang"), uangField);

        lblInfoUang.setWrapText(true);
        lblInfoUang.setMaxWidth(Double.MAX_VALUE);
        setInfoNetral("Masukkan nominal uang diterima.");

        gayaTombol(btnBayar, HIJAU, "#256628");
        gayaTombol(btnBatal, MERAH, "#A31F1F");
        HBox tombol = new HBox(10, btnBayar, btnBatal);
        HBox.setHgrow(btnBayar, Priority.ALWAYS);
        HBox.setHgrow(btnBatal, Priority.ALWAYS);

        kartuMetode.getChildren().addAll(form, lblInfoUang, tombol);

        // Susunan kartu atas-bawah
        kartuTagihan.setMaxWidth(Double.MAX_VALUE);
        kartuMetode.setMaxWidth(Double.MAX_VALUE);

        VBox isi = new VBox(JARAK, kartuTagihan, kartuMetode);
        VBox.setVgrow(kartuMetode, Priority.ALWAYS);

        tambah(isi);
        
//        HBox isi = new HBox(JARAK, kartuTagihan, kartuMetode);
//        kartuTagihan.setPrefWidth(300);
//        kartuMetode.setPrefWidth(300);
//        HBox.setHgrow(kartuTagihan, Priority.ALWAYS);
//        HBox.setHgrow(kartuMetode, Priority.ALWAYS);
//        VBox.setVgrow(isi, Priority.ALWAYS);
//
//        tambah(isi);
    }

    @Override
    public String getNamaHalaman() {
        return PEMBAYARAN;
    }

    // Dipanggil Controller 
    public void tampilkanTagihan(String pelanggan, String idPesanan, String jenisItem, String total) {
        pelangganInfo.setText(pelanggan);
        idInfo.setText(idPesanan);
        itemInfo.setText(jenisItem);
        totalLabel.setText(total);
    }

    public void setInfoNetral(String teks) {
        aturInfoUang(teks, COKLAT, "#FFF3E0");
    }

    public void setInfoSukses(String teks) {
        aturInfoUang(teks, HIJAU, "#E8F5E9");
    }

    public void setInfoError(String teks) {
        aturInfoUang(teks, MERAH, "#FDECEA");
    }

    private void aturInfoUang(String teks, String warnaTeks, String warnaLatar) {
        lblInfoUang.setText(teks);
        lblInfoUang.setStyle("-fx-text-fill: " + warnaTeks + "; -fx-background-color: " + warnaLatar + "; "
                + "-fx-background-radius: 8; -fx-padding: 9 12; -fx-font-weight: bold;");
    }

    public ComboBox<String> getMetodeBox() {
        return metodeBox;
    }

    public TextField getUangField() {
        return uangField;
    }

    public Button getBtnBayar() {
        return btnBayar;
    }

    public Button getBtnBatal() {
        return btnBatal;
    }
}
