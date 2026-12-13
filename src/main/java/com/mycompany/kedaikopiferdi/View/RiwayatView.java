/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.View;

import com.mycompany.kedaikopiferdi.Model.Transaksi;
import java.util.List;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import com.mycompany.kedaikopiferdi.Model.Menu;

/**
 * HALAMAN 9 - RIWAYAT TRANSAKSI
 * Tabel semua transaksi yang sudah dibayar, dengan filter metode dan pencarian nama.
 */
public class RiwayatView extends HalamanView {

    private final ComboBox<String> cbFilter = new ComboBox<>();
    private final TextField cariField = new TextField();
    private final Label lblInfo = new Label();
    private final TableView<Transaksi> tabel = buatTabel();
    private final ListView<String> listDetail = new ListView<>();

    public RiwayatView() {
        super("Riwayat Transaksi", "Daftar seluruh transaksi yang sudah dibayar. Klik baris untuk melihat rincian.");

        // Filter
        VBox kartuFilter = buatKartu("FILTER");

        cbFilter.getItems().addAll("Semua", "Tunai", "QRIS");
        cbFilter.setValue("Semua");
        aturGayaInput(cbFilter);
        cariField.setPromptText("Cari nama pelanggan");
        aturGayaInput(cariField);

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(12);
        form.addRow(0, labelForm("Metode"), cbFilter, labelForm("Pelanggan"), cariField);
        GridPane.setHgrow(cariField, Priority.ALWAYS);
        cbFilter.setPrefWidth(160);

        lblInfo.setStyle("-fx-text-fill: " + COKLAT + "; -fx-font-weight: bold;");
        kartuFilter.getChildren().addAll(form, lblInfo);

        // Tabel Daftar Transaksi 
        VBox kartuTabel = buatKartu("DAFTAR TRANSAKSI");
        tambahKolom(tabel, "ID Bayar", t -> t.getIdPembayaran());
        tambahKolom(tabel, "ID Pesanan", t -> t.getIdPesanan());
        tambahKolom(tabel, "Pelanggan", t -> t.getNamaPelanggan());
        tambahKolom(tabel, "Tanggal", t -> t.getTanggal());
        tambahKolom(tabel, "Porsi", t -> String.valueOf(t.getJumlahPorsi()));
        tambahKolom(tabel, "Metode", t -> t.getMetode());
        tambahKolom(tabel, "Total", t -> Menu.formatRupiah(t.getTotal()));
        tabel.setPlaceholder(new Label("Belum ada transaksi"));
        VBox.setVgrow(tabel, Priority.ALWAYS);
        kartuTabel.getChildren().add(tabel);

        // Rincian 
        VBox kartuDetail = buatKartu("RINCIAN TRANSAKSI");
        gayaList(listDetail, teks -> teks);
        listDetail.setMinHeight(120);
        VBox.setVgrow(listDetail, Priority.ALWAYS);
        kartuDetail.getChildren().add(listDetail);
        kartuDetail.setPrefWidth(300);
        kartuDetail.setMinWidth(260);
        kartuDetail.setMaxWidth(320);

        HBox isi = new HBox(JARAK, kartuTabel, kartuDetail);
        HBox.setHgrow(kartuTabel, Priority.ALWAYS);
        VBox.setVgrow(isi, Priority.ALWAYS);

        tambah(kartuFilter, isi);
    }

    @Override
    public String getNamaHalaman() {
        return RIWAYAT;
    }

    // Dipanggil Controller 
    public void setItems(ObservableList<Transaksi> items) {
        tabel.setItems(items);
    }

    public void setInfo(String teks) {
        lblInfo.setText(teks);
    }

    public void setDetail(List<String> baris) {
        listDetail.getItems().setAll(baris);
    }

    public ComboBox<String> getCbFilter() {
        return cbFilter;
    }

    public TextField getCariField() {
        return cariField;
    }

    public TableView<Transaksi> getTabel() {
        return tabel;
    }
}
