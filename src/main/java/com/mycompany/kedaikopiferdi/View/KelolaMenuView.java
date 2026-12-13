/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.View;

import com.mycompany.kedaikopiferdi.Model.Menu;
import com.mycompany.kedaikopiferdi.Model.Minuman;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * HALAMAN 3 - KELOLA MENU
 * Menambah, mengubah, dan menghapus menu (Minuman, Makanan, Snack).
 */
public class KelolaMenuView extends HalamanView {

    private final TextField idField = new TextField();
    private final ComboBox<String> cbJenis = new ComboBox<>();
    private final TextField namaField = new TextField();
    private final TextField hargaField = new TextField();
    private final TextField deskripsiField = new TextField();
    private final ComboBox<String> cbUkuran = new ComboBox<>();
    private final ComboBox<String> cbSuhu = new ComboBox<>();

    private final Button btnSimpan = new Button("Tambah Menu");
    private final Button btnReset = new Button("Reset Form");
    private final Button btnHapus = new Button("Hapus Menu");
    private final TableView<Menu> tabel = buatTabel();

    public KelolaMenuView() {
        super("Kelola Menu", "Tambah, ubah, dan hapus menu. Jenis menu menentukan class yang dibuat (inheritance).");

        // Form Menu
        VBox kartuForm = buatKartu("FORM MENU");

        idField.setPromptText("Dibuat otomatis");
        idField.setEditable(false);
        cbJenis.getItems().addAll("Minuman", "Makanan", "Snack");
        cbJenis.setValue("Minuman");
        namaField.setPromptText("Nama menu");
        hargaField.setPromptText("Harga dasar (angka)");
        deskripsiField.setPromptText("Deskripsi singkat");
        cbUkuran.getItems().addAll("Normal", "Large", "ExtraLarge");
        cbUkuran.setValue("Normal");
        cbSuhu.getItems().addAll("Panas", "Dingin");
        cbSuhu.setValue("Panas");

        aturGayaInput(idField);
        aturGayaInput(cbJenis);
        aturGayaInput(namaField);
        aturGayaInput(hargaField);
        aturGayaInput(deskripsiField);
        aturGayaInput(cbUkuran);
        aturGayaInput(cbSuhu);

        GridPane form = buatGridForm(LEBAR_LABEL);
        form.addRow(0, labelForm("ID Menu"), idField);
        form.addRow(1, labelForm("Jenis"), cbJenis);
        form.addRow(2, labelForm("Nama"), namaField);
        form.addRow(3, labelForm("Harga"), hargaField);
        form.addRow(4, labelForm("Deskripsi"), deskripsiField);
        form.addRow(5, labelForm("Ukuran"), cbUkuran);
        form.addRow(6, labelForm("Suhu"), cbSuhu);

        Label petunjuk = labelRedup("Ukuran dan suhu hanya berlaku untuk Minuman. "
                + "Klik baris tabel untuk mengubah atau menghapus menu.");

        gayaTombol(btnSimpan, COKLAT, "#563B2A");
        gayaTombolSekunder(btnReset);
        gayaTombol(btnHapus, MERAH, "#A31F1F");

        HBox tombolBawah = new HBox(10, btnReset, btnHapus);
        HBox.setHgrow(btnReset, Priority.ALWAYS);
        HBox.setHgrow(btnHapus, Priority.ALWAYS);

        kartuForm.getChildren().addAll(form, petunjuk, btnSimpan, tombolBawah);
        kartuForm.setPrefWidth(380);
        kartuForm.setMinWidth(340);
        kartuForm.setMaxWidth(400);

        // Tabel Daftar Menu
        VBox kartuTabel = buatKartu("DAFTAR MENU");
        tambahKolom(tabel, "ID", m -> m.getIdMenu());
        tambahKolom(tabel, "Nama", m -> m.getNamaMenu());
        tambahKolom(tabel, "Kategori", m -> m.getKategori());
        tambahKolom(tabel, "Harga Dasar", m -> Menu.formatRupiah(m.getHarga()));
        // Polymorphism: hitungHarga() berbeda untuk tiap jenis menu
        tambahKolom(tabel, "Harga Akhir", m -> Menu.formatRupiah(m.hitungHarga()));
        tambahKolom(tabel, "Detail", m -> (m instanceof Minuman)
                ? ((Minuman) m).getUkuran() + " / " + ((Minuman) m).getSuhu()
                : m.getDeskripsi());
        VBox.setVgrow(tabel, Priority.ALWAYS);
        kartuTabel.getChildren().add(tabel);
        HBox.setHgrow(kartuTabel, Priority.ALWAYS);

        HBox isi = new HBox(JARAK, kartuForm, kartuTabel);
        VBox.setVgrow(isi, Priority.ALWAYS);
        tambah(isi);

        setModeUbah(false);
    }

    @Override
    public String getNamaHalaman() {
        return KELOLA_MENU;
    }

    // Dipanggil Controller 
    public void setDaftar(ObservableList<Menu> daftar) {
        tabel.setItems(daftar);
    }

    // true = sedang mengubah menu terpilih (jenis tidak boleh diganti)
    public void setModeUbah(boolean ubah) {
        btnSimpan.setText(ubah ? "Perbarui Menu" : "Tambah Menu");
        btnHapus.setDisable(!ubah);
        cbJenis.setDisable(ubah);
    }

    // Ukuran dan suhu hanya aktif untuk Minuman
    public void setPilihanMinuman(boolean aktif) {
        cbUkuran.setDisable(!aktif);
        cbSuhu.setDisable(!aktif);
    }

    public void kosongkanForm() {
        idField.clear();
        namaField.clear();
        hargaField.clear();
        deskripsiField.clear();
        cbJenis.setValue("Minuman");
        cbUkuran.setValue("Normal");
        cbSuhu.setValue("Panas");
        tandaiError(namaField, false);
        tandaiError(hargaField, false);
    }

    public TextField getIdField() {
        return idField;
    }

    public ComboBox<String> getCbJenis() {
        return cbJenis;
    }

    public TextField getNamaField() {
        return namaField;
    }

    public TextField getHargaField() {
        return hargaField;
    }

    public TextField getDeskripsiField() {
        return deskripsiField;
    }

    public ComboBox<String> getCbUkuran() {
        return cbUkuran;
    }

    public ComboBox<String> getCbSuhu() {
        return cbSuhu;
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

    public TableView<Menu> getTabel() {
        return tabel;
    }
}
