/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.View;

import com.mycompany.kedaikopiferdi.Model.Menu;
import com.mycompany.kedaikopiferdi.Model.Pelanggan;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;

/**
 * HALAMAN 4 - PILIH MENU
 * Memilih pelanggan, memilih menu dari daftar, mengisi jumlah dan catatan.
 */
public class PemesananView extends HalamanView {

    private final ComboBox<Pelanggan> cbPelanggan = new ComboBox<>();
    private final ListView<Menu> listMenu = new ListView<>();
    private final Spinner<Integer> jumlahSpinner = new Spinner<>(1, 20, 1);
    private final TextField catatanField = new TextField();
    private final Label lblMenuDipilih = new Label("Belum ada menu dipilih");
    private final Label lblInfoKeranjang = new Label("Keranjang masih kosong");
    private final Button btnTambah = new Button("Tambah ke Keranjang");
    private final Button btnLihatKeranjang = new Button("Lihat Keranjang");

    public PemesananView() {
        super("Pilih Menu", "Pilih pelanggan dan menu, tentukan jumlah, lalu tambahkan ke keranjang.");

        // Kartu pelanggan 
        VBox kartuPelanggan = buatKartu("PELANGGAN PEMESAN");

        cbPelanggan.setPromptText("Pilih pelanggan");
        cbPelanggan.setConverter(new StringConverter<Pelanggan>() {
            @Override
            public String toString(Pelanggan p) {
                return (p == null) ? "" : p.getIdPelanggan() + " - " + p.getNama();
            }

            @Override
            public Pelanggan fromString(String teks) {
                return null;
            }
        });
        aturGayaInput(cbPelanggan);

        Label petunjukPelanggan = labelRedup("Pelanggan terkunci selama pesanan berjalan. "
                + "Tambah pelanggan baru di halaman Data Pelanggan.");

        kartuPelanggan.getChildren().addAll(cbPelanggan, petunjukPelanggan);

        // Kartu detail pesanan 
        VBox kartuDetail = buatKartu("DETAIL PESANAN");

        lblMenuDipilih.setWrapText(true);
        lblMenuDipilih.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-weight: bold; "
                + "-fx-background-color: #FFF1E0; -fx-background-radius: 8; -fx-padding: 10 12;");
        lblMenuDipilih.setMaxWidth(Double.MAX_VALUE);

        jumlahSpinner.setEditable(true);
        aturGayaInput(jumlahSpinner);
        catatanField.setPromptText("contoh: less sugar");
        aturGayaInput(catatanField);

        GridPane form = buatGridForm(LEBAR_LABEL);
        form.addRow(0, labelForm("Jumlah"), jumlahSpinner);
        form.addRow(1, labelForm("Catatan"), catatanField);

        gayaTombol(btnTambah, COKLAT, "#563B2A");
        gayaTombolSekunder(btnLihatKeranjang);

        lblInfoKeranjang.setStyle("-fx-text-fill: " + TEKS_REDUP + "; -fx-font-weight: bold;");

        kartuDetail.getChildren().addAll(lblMenuDipilih, form, btnTambah, btnLihatKeranjang, lblInfoKeranjang);

        VBox kolomKiri = new VBox(JARAK, kartuPelanggan, kartuDetail);
        VBox.setVgrow(kartuDetail, Priority.ALWAYS);

        // Kartu daftar menu
        VBox kartuMenu = buatKartu("DAFTAR MENU  (klik 2x untuk menambahkan)");
        gayaList(listMenu, m -> m.getNamaMenu() + "   -   " + Menu.formatRupiah(m.hitungHarga())
                + "   (" + m.getKategori() + ")");
        listMenu.setMinHeight(200);
        VBox.setVgrow(listMenu, Priority.ALWAYS);
        kartuMenu.getChildren().add(listMenu);

        // Grid 2 kolom: 40% kiri, 60% kanan 
        GridPane grid = new GridPane();
        grid.setHgap(JARAK);

        ColumnConstraints kolomA = new ColumnConstraints();
        kolomA.setPercentWidth(40);
        ColumnConstraints kolomB = new ColumnConstraints();
        kolomB.setPercentWidth(60);
        grid.getColumnConstraints().addAll(kolomA, kolomB);

        RowConstraints baris = new RowConstraints();
        baris.setVgrow(Priority.ALWAYS);
        grid.getRowConstraints().add(baris);

        grid.add(kolomKiri, 0, 0);
        grid.add(kartuMenu, 1, 0);
        VBox.setVgrow(grid, Priority.ALWAYS);

        tambah(grid);
    }

    @Override
    public String getNamaHalaman() {
        return PEMESANAN;
    }

    // Dipanggil Controller 
    public void setDaftarMenu(ObservableList<Menu> daftar) {
        listMenu.setItems(daftar);
    }

    public void setDaftarPelanggan(ObservableList<Pelanggan> daftar) {
        cbPelanggan.setItems(daftar);
    }

    public void setMenuDipilih(String teks) {
        lblMenuDipilih.setText(teks);
    }

    public void setInfoKeranjang(String teks) {
        lblInfoKeranjang.setText(teks);
    }

    public ComboBox<Pelanggan> getCbPelanggan() {
        return cbPelanggan;
    }

    public ListView<Menu> getListMenu() {
        return listMenu;
    }

    public Spinner<Integer> getJumlahSpinner() {
        return jumlahSpinner;
    }

    public TextField getCatatanField() {
        return catatanField;
    }

    public Button getBtnTambah() {
        return btnTambah;
    }

    public Button getBtnLihatKeranjang() {
        return btnLihatKeranjang;
    }
}
