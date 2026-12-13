/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.View;

import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * HALAMAN 8 - STRUK PEMBAYARAN
 * Menampilkan struk pembayaran dan menyimpannya ke file teks.
 */
public class StrukView extends HalamanView {

    private final TextArea strukArea = new TextArea();
    private final Button btnSimpan = new Button("Simpan Struk ke File (.txt)");
    private final Button btnPesananBaru = new Button("Buat Pesanan Baru");
    private final Button btnBersihkan = new Button("Bersihkan Struk");

    public StrukView() {
        super("Struk", "Struk dibuat otomatis setelah pembayaran berhasil dan bisa disimpan ke file.");

        VBox kartu = buatKartu("STRUK PEMBAYARAN");

        strukArea.setEditable(false);
        strukArea.setWrapText(true);
        strukArea.setMinHeight(200);
        strukArea.setPromptText("Struk akan muncul di sini setelah pembayaran berhasil.");
        strukArea.setStyle("-fx-font-family: 'Consolas', 'Courier New', monospace; -fx-font-size: 13px; "
                + "-fx-control-inner-background: #FFFDF8; -fx-border-color: " + GARIS_INPUT + "; "
                + "-fx-border-radius: 8; -fx-background-radius: 8;");
        VBox.setVgrow(strukArea, Priority.ALWAYS);

        gayaTombol(btnSimpan, COKLAT, "#563B2A");
        gayaTombol(btnPesananBaru, HIJAU, "#256628");
        gayaTombolSekunder(btnBersihkan);

        HBox tombol = new HBox(10, btnSimpan, btnPesananBaru, btnBersihkan);
        HBox.setHgrow(btnSimpan, Priority.ALWAYS);
        HBox.setHgrow(btnPesananBaru, Priority.ALWAYS);
        HBox.setHgrow(btnBersihkan, Priority.ALWAYS);

        kartu.getChildren().addAll(strukArea, tombol);
        VBox.setVgrow(kartu, Priority.ALWAYS);

        tambah(kartu);
    }

    @Override
    public String getNamaHalaman() {
        return STRUK;
    }

    // ===== Dipanggil Controller =====
    public void setStruk(String teks) {
        strukArea.setText(teks);
    }

    public String getStruk() {
        return strukArea.getText();
    }

    public void clearStruk() {
        strukArea.clear();
    }

    public Button getBtnSimpan() {
        return btnSimpan;
    }

    public Button getBtnPesananBaru() {
        return btnPesananBaru;
    }

    public Button getBtnBersihkan() {
        return btnBersihkan;
    }
}
