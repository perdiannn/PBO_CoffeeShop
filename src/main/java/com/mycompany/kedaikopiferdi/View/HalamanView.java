/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.View;

import java.util.function.Function;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * HALAMAN VIEW (abstract class)
 * Kerangka bersama untuk semua halaman aplikasi.
 *
 * Konsep PBO:
 * - Abstraction  : class abstract dengan method abstract getNamaHalaman()
 * - Inheritance  : 10 halaman (DashboardView, PelangganView, dst) mewarisi class ini
 * - Polymorphism : menu navigasi memanggil getNamaHalaman() dan getRoot()
 *                  pada tipe HalamanView, hasilnya berbeda untuk tiap halaman
 */
public abstract class HalamanView {

    // NAMA HALAMAN (dipakai menu dan perpindahan halaman)
    public static final String DASHBOARD = "Dashboard";
    public static final String PELANGGAN = "Data Pelanggan";
    public static final String KELOLA_MENU = "Kelola Menu";
    public static final String PEMESANAN = "Pilih Menu";
    public static final String RINGKASAN = "Ringkasan Pesanan";
    public static final String KERANJANG = "Keranjang";
    public static final String PEMBAYARAN = "Pembayaran";
    public static final String STRUK = "Struk";
    public static final String RIWAYAT = "Riwayat Transaksi";
    public static final String LAPORAN = "Laporan Penjualan";

    // PALET WARNA TEMA KOPI
    protected static final String COKLAT_TUA = "#3E2723";
    protected static final String COKLAT = "#6F4E37";
    protected static final String KARAMEL = "#C68B59";
    protected static final String LATAR = "#F7F1EA";
    protected static final String KRIM_MUDA = "#FBF6F0";
    protected static final String GARIS = "#E4D5C3";
    protected static final String GARIS_INPUT = "#D7C4B0";
    protected static final String HIJAU = "#2E7D32";
    protected static final String MERAH = "#C62828";
    protected static final String TEKS_REDUP = "#8D6E63";

    // Ukuran seragam 
    protected static final double TINGGI_INPUT = 38;
    protected static final double TINGGI_TOMBOL = 40;
    protected static final double LEBAR_LABEL = 85;
    protected static final double JARAK = 16;

    protected static final String GAYA_FIELD =
            "-fx-background-color: " + KRIM_MUDA + "; -fx-background-radius: 8; "
            + "-fx-border-color: " + GARIS_INPUT + "; -fx-border-radius: 8; -fx-padding: 0 10;";

    protected static final String GAYA_FIELD_ERROR =
            "-fx-background-color: " + KRIM_MUDA + "; -fx-background-radius: 8; "
            + "-fx-border-color: " + MERAH + "; -fx-border-width: 1.5; -fx-border-radius: 8; -fx-padding: 0 10;";

    protected static final String GAYA_PILIHAN =
            "-fx-background-color: " + KRIM_MUDA + "; -fx-background-radius: 8; "
            + "-fx-border-color: " + GARIS_INPUT + "; -fx-border-radius: 8;";

    // Isi halaman
    private final VBox konten = new VBox(JARAK);
    private Runnable saatDitampilkan;

    protected HalamanView(String judul, String deskripsi) {
        Label lblJudul = new Label(judul);
        lblJudul.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: " + COKLAT_TUA + ";");

        Label lblDeskripsi = new Label(deskripsi);
        lblDeskripsi.setWrapText(true);
        lblDeskripsi.setStyle("-fx-text-fill: " + TEKS_REDUP + "; -fx-font-size: 13px;");

        konten.setPadding(new Insets(24));
        konten.getChildren().add(new VBox(4, lblJudul, lblDeskripsi));
    }

    // Setiap halaman wajib menyebutkan namanya sendiri
    public abstract String getNamaHalaman();

    public Parent getRoot() {
        return konten;
    }

    protected void tambah(Node... isi) {
        konten.getChildren().addAll(isi);
    }

    // Aksi yang dijalankan setiap kali halaman ditampilkan (misalnya memperbarui data)
    public void setSaatDitampilkan(Runnable aksi) {
        this.saatDitampilkan = aksi;
    }

    public void jalankanSaatDitampilkan() {
        if (saatDitampilkan != null) {
            saatDitampilkan.run();
        }
    }

    // KOMPONEN TAMPILAN BERSAMA
    // Kartu putih dengan judul dan garis pemisah
    protected VBox buatKartu(String judul) {
        VBox card = new VBox(12);
        card.setPadding(new Insets(18));
        card.setMaxWidth(Double.MAX_VALUE);
        card.setMaxHeight(Double.MAX_VALUE);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 14; "
                + "-fx-border-color: " + GARIS + "; -fx-border-radius: 14; "
                + "-fx-effect: dropshadow(gaussian, rgba(62,39,35,0.10), 10, 0, 0, 3);");

        Label heading = new Label(judul);
        heading.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-size: 14px; -fx-font-weight: bold;");

        Region garis = new Region();
        garis.setMinHeight(1);
        garis.setPrefHeight(1);
        garis.setMaxHeight(1);
        garis.setStyle("-fx-background-color: " + GARIS + ";");

        card.getChildren().addAll(heading, garis);
        return card;
    }

    // Grid dua kolom: label (lebar tetap) + isi (melebar)
    protected GridPane buatGridForm(double lebarLabel) {
        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);

        ColumnConstraints kolomLabel = new ColumnConstraints(lebarLabel);
        ColumnConstraints kolomIsi = new ColumnConstraints();
        kolomIsi.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(kolomLabel, kolomIsi);
        return grid;
    }

    protected Label labelForm(String teks) {
        Label label = new Label(teks);
        label.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-weight: bold;");
        return label;
    }

    protected Label labelRedup(String teks) {
        Label label = new Label(teks);
        label.setWrapText(true);
        label.setStyle("-fx-text-fill: " + TEKS_REDUP + "; -fx-font-size: 12px;");
        return label;
    }

    // Baris informasi: label redup + nilai tebal
    protected void tambahBarisInfo(GridPane grid, int baris, String teks, Label nilai) {
        Label label = new Label(teks);
        label.setStyle("-fx-text-fill: " + TEKS_REDUP + "; -fx-font-weight: bold;");
        nilai.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-weight: bold;");
        grid.addRow(baris, label, nilai);
    }

    // Semua input: tinggi sama, lebar mengikuti kolom
    protected void aturGayaInput(Control input) {
        input.setMinHeight(TINGGI_INPUT);
        input.setPrefHeight(TINGGI_INPUT);
        input.setMaxWidth(Double.MAX_VALUE);
        input.setStyle(input instanceof TextField ? GAYA_FIELD : GAYA_PILIHAN);
    }

    // Border merah jika tidak valid, kembali normal jika valid
    public void tandaiError(TextField tf, boolean error) {
        tf.setStyle(error ? GAYA_FIELD_ERROR : GAYA_FIELD);
    }

    // Tombol berwarna, tinggi seragam, dengan efek hover
    protected void gayaTombol(Button tombol, String warna, String warnaHover) {
        tombol.setMaxWidth(Double.MAX_VALUE);
        tombol.setMinHeight(TINGGI_TOMBOL);
        tombol.setPrefHeight(TINGGI_TOMBOL);
        tombol.setStyle(cssTombol(warna));
        tombol.setOnMouseEntered(e -> tombol.setStyle(cssTombol(warnaHover)));
        tombol.setOnMouseExited(e -> tombol.setStyle(cssTombol(warna)));
    }

    private String cssTombol(String warna) {
        return "-fx-background-color: " + warna + "; -fx-text-fill: white; -fx-font-weight: bold; "
                + "-fx-background-radius: 8; -fx-cursor: hand;";
    }

    // Tombol sekunder (krim)
    protected void gayaTombolSekunder(Button tombol) {
        tombol.setMaxWidth(Double.MAX_VALUE);
        tombol.setMinHeight(TINGGI_TOMBOL);
        tombol.setPrefHeight(TINGGI_TOMBOL);
        tombol.setStyle("-fx-background-color: #F1E6DA; -fx-text-fill: " + COKLAT_TUA + "; "
                + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand;");
    }

    // ListView dengan baris selang-seling dan warna karamel untuk item terpilih
    protected <T> void gayaList(ListView<T> list, Function<T, String> teks) {
        list.setStyle("-fx-background-color: white; -fx-background-radius: 8; "
                + "-fx-border-color: " + GARIS_INPUT + "; -fx-border-radius: 8;");
        list.setCellFactory(l -> new ListCell<T>() {

            private void terapkanGaya() {
                if (isEmpty()) {
                    setStyle("-fx-background-color: transparent;");
                } else if (isSelected()) {
                    setStyle("-fx-background-color: " + KARAMEL + "; -fx-text-fill: white; "
                            + "-fx-padding: 9 12; -fx-background-radius: 6;");
                } else {
                    String latar = (getIndex() % 2 == 0) ? "white" : KRIM_MUDA;
                    setStyle("-fx-background-color: " + latar + "; -fx-text-fill: " + COKLAT_TUA + "; "
                            + "-fx-padding: 9 12;");
                }
            }

            @Override
            protected void updateItem(T item, boolean kosong) {
                super.updateItem(item, kosong);
                setText(kosong || item == null ? null : teks.apply(item));
                terapkanGaya();
            }

            @Override
            public void updateSelected(boolean terpilih) {
                super.updateSelected(terpilih);
                terapkanGaya();
            }
        });
    }

    // Tabel dengan gaya seragam
    protected <T> TableView<T> buatTabel() {
        TableView<T> tabel = new TableView<>();
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabel.setPlaceholder(new Label("Belum ada data"));
        tabel.setMinHeight(120);
        tabel.setStyle("-fx-background-color: white; -fx-background-radius: 8; "
                + "-fx-border-color: " + GARIS_INPUT + "; -fx-border-radius: 8;");
        return tabel;
    }

    // Menambah kolom teks ke tabel. Kolom tidak bisa diurutkan (aman untuk FilteredList)
    protected <T> void tambahKolom(TableView<T> tabel, String judul, Function<T, String> isi) {
        TableColumn<T, String> kolom = new TableColumn<>(judul);
        kolom.setCellValueFactory(data -> new SimpleStringProperty(isi.apply(data.getValue())));
        kolom.setSortable(false);
        tabel.getColumns().add(kolom);
    }
}

