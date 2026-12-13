/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.View;

import com.mycompany.kedaikopiferdi.Model.Pelanggan;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * HALAMAN 2 - DATA PELANGGAN
 * Form nama dan email dengan tombol Simpan Data, Reset Form, Hapus Data,
 * serta tabel daftar pelanggan.
 */
public class PelangganView extends HalamanView {

    private final TextField namaField = new TextField();
    private final TextField emailField = new TextField();
    private final Button btnSimpan = new Button("Simpan Data");
    private final Button btnReset = new Button("Reset Form");
    private final Button btnHapus = new Button("Hapus Data");
    private final TableView<Pelanggan> tabel = buatTabel();

    public PelangganView() {
        super("Data Pelanggan", "Kelola data pelanggan: simpan, ubah, reset, dan hapus.");

        // Form Pelanggan
        VBox kartuForm = buatKartu("FORM PELANGGAN");

        namaField.setPromptText("Masukkan nama pelanggan");
        emailField.setPromptText("Masukkan email pelanggan");
        aturGayaInput(namaField);
        aturGayaInput(emailField);

        GridPane form = buatGridForm(LEBAR_LABEL);
        form.addRow(0, labelForm("Nama"), namaField);
        form.addRow(1, labelForm("Email"), emailField);

        Label petunjuk = labelRedup("Klik salah satu baris pada tabel untuk mengubah atau menghapus data.");

        gayaTombol(btnSimpan, COKLAT, "#563B2A");
        gayaTombolSekunder(btnReset);
        gayaTombol(btnHapus, MERAH, "#A31F1F");

        HBox tombolBawah = new HBox(10, btnReset, btnHapus);
        HBox.setHgrow(btnReset, Priority.ALWAYS);
        HBox.setHgrow(btnHapus, Priority.ALWAYS);

        kartuForm.getChildren().addAll(form, petunjuk, btnSimpan, tombolBawah);
//        kartuForm.setPrefWidth(380);
//        kartuForm.setMinWidth(340);
//        kartuForm.setMaxWidth(400);

        // Tabel Daftar Pelanggan
        VBox kartuTabel = buatKartu("DAFTAR PELANGGAN");
        tambahKolom(tabel, "ID", p -> p.getIdPelanggan());
        tambahKolom(tabel, "Nama", p -> p.getNama());
        tambahKolom(tabel, "Email", p -> p.getEmail());
        VBox.setVgrow(tabel, Priority.ALWAYS);
        kartuTabel.getChildren().add(tabel);
        HBox.setHgrow(kartuTabel, Priority.ALWAYS);

        // Susunan kartu atas-bawah
        kartuForm.setMaxWidth(Double.MAX_VALUE);
        kartuTabel.setMaxWidth(Double.MAX_VALUE);

        VBox isi = new VBox(JARAK, kartuForm, kartuTabel);
        VBox.setVgrow(kartuTabel, Priority.ALWAYS);

        tambah(isi);
        
//        HBox isi = new HBox(JARAK, kartuForm, kartuTabel);
//        VBox.setVgrow(isi, Priority.ALWAYS);
//        tambah(isi);

        setModeUbah(false);
    }

    @Override
    public String getNamaHalaman() {
        return PELANGGAN;
    }

    // Dipanggil Controller
    public void setDaftar(ObservableList<Pelanggan> daftar) {
        tabel.setItems(daftar);
    }

    // true = sedang mengubah data terpilih
    public void setModeUbah(boolean ubah) {
        btnSimpan.setText(ubah ? "Perbarui Data" : "Simpan Data");
        btnHapus.setDisable(!ubah);
    }

    public void kosongkanForm() {
        namaField.clear();
        emailField.clear();
        tandaiError(namaField, false);
        tandaiError(emailField, false);
    }

    public TextField getNamaField() {
        return namaField;
    }

    public TextField getEmailField() {
        return emailField;
    }

    public Button getBtnSimpan() {
        return btnSimpan;
    }

    public Button getBtnReset() {
        return btnReset;
    }

    public Button getBtnHapus() {
        return btnHapus;
    }

    public TableView<Pelanggan> getTabel() {
        return tabel;
    }
}
