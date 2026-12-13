/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.View;

import com.mycompany.kedaikopiferdi.Model.ItemPesanan;
import com.mycompany.kedaikopiferdi.Model.Menu;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * HALAMAN 6 - KERANJANG
 * Tabel item yang dipesan, hapus item, dan total belanja.
 */
public class KeranjangView extends HalamanView {

    private final TableView<ItemPesanan> tabel = buatTabel();
    private final Label lblInfoJumlah = new Label("0 jenis item  |  0 porsi");
    private final Label totalLabel = new Label("Rp0");
    private final Button btnHapus = new Button("Hapus Item Terpilih");
    private final Button btnKosongkan = new Button("Kosongkan Keranjang");
    private final Button btnLanjut = new Button("Lanjut ke Pembayaran");

    public KeranjangView() {
        super("Keranjang", "Periksa item yang dipesan. Total belanja dihitung otomatis.");

        VBox kartu = buatKartu("ISI KERANJANG");

        tambahKolom(tabel, "Menu", i -> i.getMenu().getNamaMenu());
        tambahKolom(tabel, "Kategori", i -> i.getMenu().getKategori());
        tambahKolom(tabel, "Harga Satuan", i -> Menu.formatRupiah(i.getMenu().hitungHarga()));
        tambahKolom(tabel, "Jumlah", i -> String.valueOf(i.getJumlah()));
        tambahKolom(tabel, "Catatan", i -> (i.getCatatan() == null || i.getCatatan().isEmpty())
                ? "-" : i.getCatatan());
        tambahKolom(tabel, "Subtotal", i -> Menu.formatRupiah(i.subtotal()));
        tabel.setPlaceholder(new Label("Keranjang masih kosong"));
        VBox.setVgrow(tabel, Priority.ALWAYS);

        lblInfoJumlah.setStyle("-fx-text-fill: " + TEKS_REDUP + "; -fx-font-weight: bold;");

        gayaTombol(btnHapus, KARAMEL, "#B07848");
        btnHapus.setDisable(true);
        gayaTombolSekunder(btnKosongkan);
        HBox tombolAtas = new HBox(10, btnHapus, btnKosongkan, btnLanjut);
        HBox.setHgrow(btnHapus, Priority.ALWAYS);
        HBox.setHgrow(btnKosongkan, Priority.ALWAYS);
        HBox.setHgrow(btnLanjut, Priority.ALWAYS);

        // Total Pembayaran
        Label labelTotal = new Label("TOTAL BAYAR");
        labelTotal.setStyle("-fx-text-fill: " + TEKS_REDUP + "; -fx-font-size: 11px; -fx-font-weight: bold;");
        totalLabel.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-size: 26px; -fx-font-weight: bold;");
        VBox kotakTotal = new VBox(2, labelTotal, totalLabel);
        kotakTotal.setStyle("-fx-background-color: #FFF1E0; -fx-background-radius: 10; -fx-padding: 10 16;");
        HBox.setHgrow(kotakTotal, Priority.ALWAYS);
        kotakTotal.setMaxWidth(Double.MAX_VALUE);

        gayaTombol(btnLanjut, HIJAU, "#256628");

        kartu.getChildren().addAll(tabel, lblInfoJumlah, tombolAtas, kotakTotal);
        VBox.setVgrow(kartu, Priority.ALWAYS);

        tambah(kartu);
    }

    @Override
    public String getNamaHalaman() {
        return KERANJANG;
    }

    // Dipanggil Controller 
    public void setItems(ObservableList<ItemPesanan> items) {
        tabel.setItems(items);
    }

    public void setTotal(String total) {
        totalLabel.setText(total);
    }

    public void setInfoJumlah(String teks) {
        lblInfoJumlah.setText(teks);
    }

    public TableView<ItemPesanan> getTabel() {
        return tabel;
    }

    public Button getBtnHapus() {
        return btnHapus;
    }

    public Button getBtnKosongkan() {
        return btnKosongkan;
    }

    public Button getBtnLanjut() {
        return btnLanjut;
    }
}
