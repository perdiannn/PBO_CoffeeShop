/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.View;

import java.util.HashMap;
import java.util.Map;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.animation.PauseTransition;
import javafx.geometry.Bounds;
import javafx.stage.Popup;
import javafx.util.Duration;

/**
 * VIEW UTAMA (kerangka aplikasi)
 * Berisi menu navigasi di sisi kiri, area halaman di tengah, dan bilah status di bawah.
 * Halaman-halaman (turunan HalamanView) didaftarkan oleh Controller lewat tambahHalaman().
 */
public class KedaiKopiView {

    private final BorderPane root = new BorderPane();
    // Notifikasi sementara (Toast Notification)
    private final Popup statusPopup = new Popup();
    private final PauseTransition timerPopup
            = new PauseTransition(Duration.seconds(6));
    private final VBox sidebar = new VBox(4);
    private final ScrollPane areaHalaman = new ScrollPane();
    private final Label statusLabel = new Label();

    // Polymorphism: semua halaman disimpan bertipe HalamanView
    private final Map<String, HalamanView> daftarHalaman = new HashMap<>();
    private final Map<String, Button> tombolNavigasi = new HashMap<>();
    private String halamanAktif = "";

    public KedaiKopiView() {
        root.setStyle("-fx-background-color: " + HalamanView.LATAR + ";");

        // Sidebar
        Label brand = new Label("KEDAI KOPI FERDI");
        brand.setStyle("-fx-text-fill: white; -fx-font-size: 17px; -fx-font-weight: bold;");
        Label sub = new Label("Sistem Pemesanan Coffee Shop");
        sub.setStyle("-fx-text-fill: #E8D3BD; -fx-font-size: 11px;");
        VBox kepala = new VBox(3, brand, sub);
        kepala.setPadding(new Insets(4, 8, 14, 8));

        sidebar.getChildren().add(kepala);
        sidebar.setPadding(new Insets(20, 14, 20, 14));
        sidebar.setPrefWidth(230);
        sidebar.setMinWidth(230);
        sidebar.setStyle("-fx-background-color: " + HalamanView.COKLAT_TUA + ";");

        // Area halaman
        areaHalaman.setFitToWidth(true);
        areaHalaman.setFitToHeight(true);
        areaHalaman.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        areaHalaman.setStyle("-fx-background: " + HalamanView.LATAR + "; "
                + "-fx-background-color: " + HalamanView.LATAR + ";");

        // Bilah status 
        // Pengaturan notifikasi
        statusLabel.setWrapText(true);
        statusLabel.setPrefWidth(320);
        statusLabel.setMaxWidth(320);

        statusPopup.getContent().add(statusLabel);
        statusPopup.setAutoHide(false);

        // Notifikasi otomatis menghilang setelah 6 detik
        timerPopup.setOnFinished(event -> statusPopup.hide());

        root.setLeft(sidebar);
        root.setCenter(areaHalaman);

        // Status awal
        setStatusInfo("Selamat datang di Kedai Kopi Ferdi.");
        
        
//        statusLabel.setWrapText(true);
//        setStatusInfo("Selamat datang di Kedai Kopi Ferdi.");
//        HBox barStatus = new HBox(statusLabel);
//        barStatus.setAlignment(Pos.CENTER_LEFT);
//        barStatus.setPadding(new Insets(10, 20, 10, 20));
//        barStatus.setStyle("-fx-background-color: white; -fx-border-color: " + HalamanView.GARIS
//                + " transparent transparent transparent;");
//
//        root.setLeft(sidebar);
//        root.setCenter(areaHalaman);
//        root.setBottom(barStatus);
    }

    // NAVIGASI

    // Judul kelompok menu di sidebar (contoh: TRANSAKSI)
    public void tambahSeksi(String teks) {
        Label label = new Label(teks);
        label.setPadding(new Insets(14, 8, 4, 8));
        label.setStyle("-fx-text-fill: #BCAAA4; -fx-font-size: 10px; -fx-font-weight: bold;");
        sidebar.getChildren().add(label);
    }

    // Mendaftarkan halaman dan membuat tombol menunya
    public void tambahHalaman(HalamanView halaman) {
        String nama = halaman.getNamaHalaman();   // Polymorphism: tiap halaman punya nama sendiri
        daftarHalaman.put(nama, halaman);

        Button tombol = new Button(nama);
        tombol.setMaxWidth(Double.MAX_VALUE);
        tombol.setAlignment(Pos.CENTER_LEFT);
        aturGayaNavigasi(tombol, false);
        tombol.setOnAction(e -> tampilkanHalaman(nama));
        tombol.setOnMouseEntered(e -> {
            if (!nama.equals(halamanAktif)) {
                tombol.setStyle(gayaNavigasiHover());
            }
        });
        tombol.setOnMouseExited(e -> aturGayaNavigasi(tombol, nama.equals(halamanAktif)));

        tombolNavigasi.put(nama, tombol);
        sidebar.getChildren().add(tombol);
    }

    public void tampilkanHalaman(String nama) {
        HalamanView halaman = daftarHalaman.get(nama);
        if (halaman == null) {
            return;
        }
        halamanAktif = nama;
        areaHalaman.setContent(halaman.getRoot());

        for (Map.Entry<String, Button> entri : tombolNavigasi.entrySet()) {
            aturGayaNavigasi(entri.getValue(), entri.getKey().equals(nama));
        }
        halaman.jalankanSaatDitampilkan();
    }

    private void aturGayaNavigasi(Button tombol, boolean aktif) {
        if (aktif) {
            tombol.setStyle("-fx-background-color: " + HalamanView.KARAMEL + "; -fx-text-fill: white; "
                    + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 10 14; -fx-cursor: hand;");
        } else {
            tombol.setStyle("-fx-background-color: transparent; -fx-text-fill: #EFEBE9; "
                    + "-fx-background-radius: 8; -fx-padding: 10 14; -fx-cursor: hand;");
        }
    }

    private String gayaNavigasiHover() {
        return "-fx-background-color: #5D4037; -fx-text-fill: white; "
                + "-fx-background-radius: 8; -fx-padding: 10 14; -fx-cursor: hand;";
    }

    
    // Menampilkan notifikasi di pojok kanan atas
    private void tampilkanNotifikasi(String pesan, String warna) {

        if (pesan == null || pesan.trim().isEmpty()) {
            return;
        }

        statusLabel.setText(pesan);

        statusLabel.setStyle(
                "-fx-background-color: " + warna + ";"
                + "-fx-text-fill: white;"
                + "-fx-font-size: 13px;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 14px 18px;"
                + "-fx-background-radius: 8px;"
                + "-fx-border-radius: 8px;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.20), 12, 0, 0, 3);"
        );

        // Pastikan aplikasi sudah memiliki Scene dan Window
        if (root.getScene() == null
                || root.getScene().getWindow() == null
                || !root.getScene().getWindow().isShowing()) {
            return;
        }

        // Mengambil posisi aplikasi pada layar
        Bounds batas = root.localToScreen(root.getBoundsInLocal());

        if (batas == null) {
            return;
        }

        // Menghentikan notifikasi sebelumnya
        timerPopup.stop();

        if (statusPopup.isShowing()) {
            statusPopup.hide();
        }

        // Posisi notifikasi di pojok kanan atas
        double posisiX = batas.getMaxX() - 340;
        double posisiY = batas.getMinY() + 20;

        statusPopup.show(
                root.getScene().getWindow(),
                posisiX,
                posisiY
        );

        // Notifikasi menghilang setelah 6 detik
        timerPopup.playFromStart();
    }

    
    // BILAH STATUS & DIALOG (dipakai Controller)
    // NOTIFIKASI STATUS (dipakai Controller)
    // Status informasi (warna biru)
    public void setStatusInfo(String pesan) {
        tampilkanNotifikasi(pesan, "#2878A0");
    }

    // Status berhasil (warna hijau)
    public void setStatusSukses(String pesan) {
        tampilkanNotifikasi(pesan, "#27864A");
    }

    // Status kesalahan (warna merah)
    public void setStatusError(String pesan) {
        tampilkanNotifikasi(pesan, "#C0392B");
    }
    
    
//    public void setStatusInfo(String pesan) {
//        aturStatus(pesan, HalamanView.COKLAT, "#FFF3E0");
//    }
//
//    public void setStatusSukses(String pesan) {
//        aturStatus(pesan, HalamanView.HIJAU, "#E8F5E9");
//    }
//
//    public void setStatusError(String pesan) {
//        aturStatus(pesan, HalamanView.MERAH, "#FDECEA");
//    }
//
//    private void aturStatus(String pesan, String warnaTeks, String warnaLatar) {
//        statusLabel.setText(pesan);
//        statusLabel.setMaxWidth(Double.MAX_VALUE);
//        statusLabel.setStyle("-fx-text-fill: " + warnaTeks + "; -fx-background-color: " + warnaLatar + "; "
//                + "-fx-background-radius: 8; -fx-padding: 8 14; -fx-font-weight: bold;");
//    }

    public void tampilkanAlert(Alert.AlertType type, String judul, String pesan) {
        Alert alert = new Alert(type);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // Dialog konfirmasi: true jika pengguna menekan OK
    public boolean konfirmasi(String judul, String pesan) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, pesan, ButtonType.OK, ButtonType.CANCEL);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        return alert.showAndWait().filter(tombol -> tombol == ButtonType.OK).isPresent();
    }

    public Parent getRoot() {
        return root;
    }
}




//package com.mycompany.kedaikopiferdi.View;
//
//import com.mycompany.kedaikopiferdi.Controller.KedaiKopiController;
//import com.mycompany.kedaikopiferdi.Model.ItemPesanan;
//import com.mycompany.kedaikopiferdi.Model.Menu;
//import javafx.util.Duration;
//import java.util.function.Function;
//import javafx.collections.ObservableList;
//import javafx.animation.PauseTransition;
//import javafx.geometry.Bounds;
//import javafx.geometry.Insets;
//import javafx.geometry.Pos;
//import javafx.scene.Parent;
//import javafx.scene.control.Alert;
//import javafx.scene.control.Button;
//import javafx.scene.control.ButtonType;
//import javafx.scene.control.ComboBox;
//import javafx.scene.control.Control;
//import javafx.scene.control.Label;
//import javafx.scene.control.ListCell;
//import javafx.scene.control.ListView;
//import javafx.scene.control.ScrollPane;
//import javafx.scene.control.Spinner;
//import javafx.scene.control.TextArea;
//import javafx.scene.control.TextField;
//import javafx.scene.layout.BorderPane;
//import javafx.scene.layout.ColumnConstraints;
//import javafx.scene.layout.GridPane;
//import javafx.scene.layout.HBox;
//import javafx.scene.layout.Priority;
//import javafx.scene.layout.Region;
//import javafx.scene.layout.RowConstraints;
////import javafx.scene.layout.StackPane;
//import javafx.scene.layout.VBox;
//import javafx.stage.Popup;
//import javafx.stage.Window;
//
///**
// * VIEW (MVC)
// * Hanya mengatur TAMPILAN dan menangkap EVENT dari pengguna.
// * Semua logika (validasi bisnis, pembayaran, perhitungan) diserahkan ke Controller.
// */
//
//public class KedaiKopiView {
//    // =====================================================================
//    //                         PALET WARNA TEMA KOPI
//    // =====================================================================
//    private static final String COKLAT_TUA = "#3E2723";   // header, judul kartu
//    private static final String COKLAT     = "#6F4E37";   // tombol utama, teks status
//    private static final String KARAMEL    = "#C68B59";   // aksen, item terpilih
//    private static final String LATAR      = "#F7F1EA";   // latar aplikasi
//    private static final String KRIM_MUDA  = "#FBF6F0";   // baris selang-seling, kolom input
//    private static final String GARIS      = "#E4D5C3";   // garis tepi kartu
//    private static final String GARIS_INPUT = "#D7C4B0";  // garis tepi input
//    private static final String HIJAU      = "#2E7D32";   // sukses / bayar
//    private static final String MERAH      = "#C62828";   // error / batal
//    private static final String TEKS_REDUP = "#8D6E63";   // label keterangan
//
//    // =====================================================================
//    //                          UKURAN SERAGAM
//    // =====================================================================
//    private static final double TINGGI_INPUT = 38;     // semua kolom input sama tinggi
//    private static final double TINGGI_TOMBOL = 40;    // semua tombol sama tinggi
//    private static final double LEBAR_LABEL = 85;      // semua label form sama lebar
//    private static final double JARAK = 16;            // jarak antar kartu
//
//    private static final String GAYA_FIELD =
//            "-fx-background-color: " + KRIM_MUDA + "; -fx-background-radius: 8; "
//            + "-fx-border-color: " + GARIS_INPUT + "; -fx-border-radius: 8; -fx-padding: 0 10;";
//
//    private static final String GAYA_FIELD_ERROR =
//            "-fx-background-color: " + KRIM_MUDA + "; -fx-background-radius: 8; "
//            + "-fx-border-color: " + MERAH + "; -fx-border-width: 1.5; -fx-border-radius: 8; -fx-padding: 0 10;";
//
//    private static final String GAYA_PILIHAN =
//            "-fx-background-color: " + KRIM_MUDA + "; -fx-background-radius: 8; "
//            + "-fx-border-color: " + GARIS_INPUT + "; -fx-border-radius: 8;";
//
//    // ===== Komponen =====
//    private final BorderPane root;
//
//    // Variabel notifikasi pop-up
//    private Popup popupAktif;
//    private PauseTransition timerPopup;
//
//    // Ringkasan pesanan
//    private final Label pelangganInfo = new Label("-");
//    private final Label idInfo = new Label("-");
//    private final Label itemInfo = new Label("0");
//    private final Label statusInfo = new Label("-");
//    private final Label totalLabel = new Label("Rp0");
//
//    // Input
//    private final TextField namaField = new TextField();
//    private final TextField emailField = new TextField();
//    private final TextField catatanField = new TextField();
//    private final TextField uangField = new TextField();
//    private final Spinner<Integer> jumlahSpinner = new Spinner<>(1, 20, 1);
//    private final ComboBox<String> metodeBox = new ComboBox<>();
//
//    // Daftar & output
//    private final ListView<Menu> listMenu = new ListView<>();
//    private final ListView<ItemPesanan> listKeranjang = new ListView<>();
//    private final TextArea strukArea = new TextArea();
//    private final Label statusLabel = new Label();
//
//    // Tombol
//    private final Button btnTambah = new Button("Tambah ke Keranjang");
//    private final Button btnHapus = new Button("Hapus Item Terpilih");
//    private final Button btnBayar = new Button("Bayar");
//    private final Button btnBatal = new Button("Batalkan Pesanan");
//    private final Button btnBersihkan = new Button("Bersihkan Struk");
//    private final Button btnSimpanPelanggan = new Button("Simpan Data");
//    private final Button btnResetPelanggan = new Button("Reset Form");
//    private final Button btnHapusPelanggan = new Button("Hapus Data");
//
//    public KedaiKopiView() {
//        root = new BorderPane();
//        root.setStyle("-fx-background-color: " + LATAR + ";");
//
//        // ================= HEADER =================
//        Label brand = new Label("KEDAI KOPI FERDI");
//        brand.setStyle("-fx-text-fill: #F0C89D; -fx-font-size: 11px; -fx-font-weight: bold;");
//
//        Label title = new Label("Sistem Informasi Pemesanan Coffee Shop");
//        title.setStyle("-fx-text-fill: white; -fx-font-size: 23px; -fx-font-weight: bold;");
//
//        Label subtitle = new Label("Pemesanan menu, keranjang, dan pembayaran dalam satu aplikasi");
//        subtitle.setStyle("-fx-text-fill: #E8D3BD; -fx-font-size: 12px;");
//
//        VBox header = new VBox(6, brand, title, subtitle);
//        header.setPadding(new Insets(20, 24, 20, 24));
//        header.setStyle("-fx-background-color: " + COKLAT_TUA + "; -fx-background-radius: 14;");
//
//        // ================= DATA PELANGGAN =================
//        VBox kartuPelanggan = buatKartu("DATA PELANGGAN");
//
//        namaField.setPromptText("Masukkan nama pelanggan");
//        emailField.setPromptText("Masukkan email pelanggan");
//        aturGayaInput(namaField);
//        aturGayaInput(emailField);
//        
//        GridPane formPelanggan = buatGridForm(LEBAR_LABEL);
//        formPelanggan.addRow(0, labelForm("Nama"), namaField);
//        formPelanggan.addRow(1, labelForm("Email"), emailField);
//        
//        // Tombol pengelolaan data pelanggan
//        gayaTombol(btnSimpanPelanggan, COKLAT, "#563B2A");
//        gayaTombolSekunder(btnResetPelanggan);
//        gayaTombol(btnHapusPelanggan, MERAH, "#A31F1F");
//        btnHapusPelanggan.setDisable(true);
//        
//        HBox tombolPelanggan = new HBox(8,
//            btnSimpanPelanggan, btnResetPelanggan, btnHapusPelanggan);
//        tombolPelanggan.setAlignment(Pos.CENTER);
//        HBox.setHgrow(btnSimpanPelanggan, Priority.ALWAYS);
//        HBox.setHgrow(btnResetPelanggan, Priority.ALWAYS);
//        HBox.setHgrow(btnHapusPelanggan, Priority.ALWAYS);
//
//        statusLabel.setWrapText(true);
//        statusLabel.setMaxWidth(Double.MAX_VALUE);
//        statusLabel.setText("Isi data pelanggan, lalu tekan Simpan Data.");
//        
//        kartuPelanggan.getChildren().addAll(formPelanggan, tombolPelanggan, statusLabel);
//        
////        tombolPelanggan.getChildren().addAll(
////        btnSimpanPelanggan,
////        btnResetPelanggan,
////        btnHapusPelanggan
////        );
////
////        GridPane formPelanggan = buatGridForm(LEBAR_LABEL);
////        formPelanggan.addRow(0, labelForm("Nama"), namaField);
////        formPelanggan.addRow(1, labelForm("Email"), emailField);
////
////        kartuPelanggan.getChildren().add(formPelanggan);
////        kartuPelanggan.getChildren().addAll(
////            namaField,
////            emailField,
////            tombolPelanggan
////        );
////        statusLabel.setWrapText(true);
////        statusLabel.setMaxWidth(Double.MAX_VALUE);
////        setStatusInfo("Isi data pelanggan terlebih dahulu.");
////
////        kartuPelanggan.getChildren().addAll(formPelanggan, statusLabel);
//
//        // ================= RINGKASAN PESANAN =================
//        VBox kartuRingkasan = buatKartu("RINGKASAN PESANAN");
//
//        GridPane gridInfo = buatGridForm(LEBAR_LABEL + 25);
//        tambahBarisInfo(gridInfo, 0, "Pelanggan", pelangganInfo);
//        tambahBarisInfo(gridInfo, 1, "ID Pesanan", idInfo);
//        tambahBarisInfo(gridInfo, 2, "Jumlah Item", itemInfo);
//        tambahBarisInfo(gridInfo, 3, "Status", statusInfo);
//
//        kartuRingkasan.getChildren().add(gridInfo);
//
//        // ================= PEMBAYARAN =================
//        VBox kartuPembayaran = buatKartu("PEMBAYARAN");
//
//        metodeBox.getItems().addAll("Tunai", "QRIS");
//        metodeBox.setValue("Tunai");
//        aturGayaInput(metodeBox);
//
//        uangField.setPromptText("Nominal uang diterima");
//        aturGayaInput(uangField);
//
//        GridPane formBayar = buatGridForm(LEBAR_LABEL);
//        formBayar.addRow(0, labelForm("Metode"), metodeBox);
//        formBayar.addRow(1, labelForm("Uang"), uangField);
//
//        gayaTombol(btnBayar, HIJAU, "#256628");
//        gayaTombol(btnBatal, MERAH, "#A31F1F");
//
//        HBox tombolBayar = new HBox(10, btnBayar, btnBatal);
//        HBox.setHgrow(btnBayar, Priority.ALWAYS);
//        HBox.setHgrow(btnBatal, Priority.ALWAYS);
//
//        kartuPembayaran.getChildren().addAll(formBayar, tombolBayar);
//
//        // ================= PILIH MENU =================
//        VBox kartuMenu = buatKartu("PILIH MENU");
//
//        Label petunjuk = new Label("Klik dua kali pada menu untuk menambahkannya ke keranjang.");
//        petunjuk.setWrapText(true);
//        petunjuk.setStyle("-fx-text-fill: " + TEKS_REDUP + "; -fx-font-size: 10px;");
//
//        gayaList(listMenu, m -> m.getNamaMenu() + "   -   " + Menu.formatRupiah(m.hitungHarga()));
//        listMenu.setMinHeight(200);
//        listMenu.setPrefHeight(220);
//        VBox.setVgrow(listMenu, Priority.ALWAYS);   // list mengisi sisa tinggi kartu
//
//        jumlahSpinner.setEditable(true);
//        aturGayaInput(jumlahSpinner);
//
//        catatanField.setPromptText("contoh: less sugar");
//        aturGayaInput(catatanField);
//
//        GridPane formMenu = buatGridForm(LEBAR_LABEL);
//        formMenu.addRow(0, labelForm("Jumlah"), jumlahSpinner);
//        formMenu.addRow(1, labelForm("Catatan"), catatanField);
//
//        gayaTombol(btnTambah, COKLAT, "#563B2A");
//
//        kartuMenu.getChildren().addAll(petunjuk, listMenu, formMenu, btnTambah);
//
//        // ================= KERANJANG =================
//        VBox kartuKeranjang = buatKartu("KERANJANG");
//
//        gayaList(listKeranjang, item -> item.toString());
//        listKeranjang.setMinHeight(200);
//        listKeranjang.setPrefHeight(220);
//        VBox.setVgrow(listKeranjang, Priority.ALWAYS);   // list mengisi sisa tinggi kartu
//
//        gayaTombol(btnHapus, KARAMEL, "#B07848");
//        btnHapus.setDisable(true);
//
//        Label labelTotal = new Label("TOTAL BAYAR");
//        labelTotal.setStyle("-fx-text-fill: " + TEKS_REDUP + "; -fx-font-size: 11px; -fx-font-weight: bold;");
//        totalLabel.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-size: 24px; -fx-font-weight: bold;");
//
//        VBox kotakTotal = new VBox(2, labelTotal, totalLabel);
//        kotakTotal.setPadding(new Insets(10, 16, 10, 16));
//        kotakTotal.setStyle("-fx-background-color: #FFF1E0; -fx-background-radius: 10;");
//
//        kartuKeranjang.getChildren().addAll(listKeranjang, btnHapus, kotakTotal);
//
//        // ================= STRUK =================
//        VBox kartuStruk = buatKartu("STRUK PEMBAYARAN");
//
//        strukArea.setEditable(false);
//        strukArea.setWrapText(true);
//        strukArea.setMinHeight(200);
//        strukArea.setPrefHeight(220);
//        strukArea.setStyle("-fx-font-family: 'Consolas', 'Courier New', monospace; "
//                + "-fx-control-inner-background: #FFFDF8; -fx-border-color: " + GARIS_INPUT + "; "
//                + "-fx-border-radius: 8; -fx-background-radius: 8;");
//        VBox.setVgrow(strukArea, Priority.ALWAYS);   // area struk mengisi sisa tinggi kartu
//
//        gayaTombolSekunder(btnBersihkan);
//
//        kartuStruk.getChildren().addAll(strukArea, btnBersihkan);
//
//        // ================= GRID 3 KOLOM x 2 BARIS =================
//        GridPane grid = new GridPane();
//        grid.setHgap(JARAK);
//        grid.setVgap(JARAK);
//
//        // Tiga kolom sama lebar
//        for (int i = 0; i < 3; i++) {
//            ColumnConstraints kolom = new ColumnConstraints();
//            kolom.setPercentWidth(100.0 / 3);
//            kolom.setHgrow(Priority.ALWAYS);
//            grid.getColumnConstraints().add(kolom);
//        }
//
//        // Baris atas mengikuti isi, baris bawah mengisi sisa tinggi jendela
//        RowConstraints barisAtas = new RowConstraints();
//        barisAtas.setVgrow(Priority.NEVER);
//        RowConstraints barisBawah = new RowConstraints();
//        barisBawah.setVgrow(Priority.ALWAYS);
//        grid.getRowConstraints().addAll(barisAtas, barisBawah);
//
//        grid.add(kartuPelanggan, 0, 0);
//        grid.add(kartuRingkasan, 1, 0);
//        grid.add(kartuPembayaran, 2, 0);
//        grid.add(kartuMenu, 0, 1);
//        grid.add(kartuKeranjang, 1, 1);
//        grid.add(kartuStruk, 2, 1);
//
//        // ================= SUSUN HALAMAN =================
//        VBox content = new VBox(JARAK, header, grid);
//        VBox.setVgrow(grid, Priority.ALWAYS);
//        content.setPadding(new Insets(20));
//
//        ScrollPane scrollPane = new ScrollPane(content);
//        scrollPane.setFitToWidth(true);
//        scrollPane.setFitToHeight(true);
//        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//        scrollPane.setStyle("-fx-background: " + LATAR + "; -fx-background-color: " + LATAR + ";");
//
//        root.setCenter(scrollPane);
//    }
//
//    // =====================================================================
//    //                       METODE PEMBENTUK TAMPILAN
//    // =====================================================================
//
//    // Kartu putih dengan judul dan garis pemisah. Selalu memenuhi sel grid
//    // sehingga kartu dalam satu baris sama tinggi dan sama lebar.
//    private VBox buatKartu(String judul) {
//        VBox card = new VBox(12);
//        card.setPadding(new Insets(18));
//        card.setMaxWidth(Double.MAX_VALUE);
//        card.setMaxHeight(Double.MAX_VALUE);
//        card.setStyle("-fx-background-color: white; -fx-background-radius: 14; "
//                + "-fx-border-color: " + GARIS + "; -fx-border-radius: 14; "
//                + "-fx-effect: dropshadow(gaussian, rgba(62,39,35,0.10), 10, 0, 0, 3);");
//
//        Label heading = new Label(judul);
//        heading.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-size: 14px; -fx-font-weight: bold;");
//
//        Region garis = new Region();
//        garis.setMinHeight(1);
//        garis.setPrefHeight(1);
//        garis.setMaxHeight(1);
//        garis.setStyle("-fx-background-color: " + GARIS + ";");
//
//        card.getChildren().addAll(heading, garis);
//        return card;
//    }
//
//    // Grid dua kolom: label (lebar tetap) + isi (melebar)
//    private GridPane buatGridForm(double lebarLabel) {
//        GridPane grid = new GridPane();
//        grid.setHgap(12);
//        grid.setVgap(12);
//
//        ColumnConstraints kolomLabel = new ColumnConstraints(lebarLabel);
//        ColumnConstraints kolomIsi = new ColumnConstraints();
//        kolomIsi.setHgrow(Priority.ALWAYS);
//        grid.getColumnConstraints().addAll(kolomLabel, kolomIsi);
//        return grid;
//    }
//
//    private Label labelForm(String teks) {
//        Label label = new Label(teks);
//        label.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-weight: bold;");
//        return label;
//    }
//
//    // Baris informasi: label redup + nilai tebal
//    private void tambahBarisInfo(GridPane grid, int baris, String teks, Label value) {
//        Label label = new Label(teks);
//        label.setStyle("-fx-text-fill: " + TEKS_REDUP + "; -fx-font-weight: bold;");
//        value.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-weight: bold;");
//        grid.addRow(baris, label, value);
//    }
//
//    // Semua input: tinggi sama, lebar mengikuti kolom
//    private void aturGayaInput(Control input) {
//        input.setMinHeight(TINGGI_INPUT);
//        input.setPrefHeight(TINGGI_INPUT);
//        input.setMaxWidth(Double.MAX_VALUE);
//        input.setStyle(input instanceof TextField ? GAYA_FIELD : GAYA_PILIHAN);
//    }
//
//    // Tombol berwarna, tinggi seragam, dengan efek hover
//    private void gayaTombol(Button tombol, String warna, String warnaHover) {
//        tombol.setMaxWidth(Double.MAX_VALUE);
//        tombol.setMinHeight(TINGGI_TOMBOL);
//        tombol.setPrefHeight(TINGGI_TOMBOL);
//        tombol.setStyle(cssTombol(warna));
//        tombol.setOnMouseEntered(e -> tombol.setStyle(cssTombol(warnaHover)));
//        tombol.setOnMouseExited(e -> tombol.setStyle(cssTombol(warna)));
//    }
//
//    private String cssTombol(String warna) {
//        return "-fx-background-color: " + warna + "; -fx-text-fill: white; -fx-font-weight: bold; "
//                + "-fx-background-radius: 8; -fx-cursor: hand;";
//    }
//
//    // Tombol sekunder (krim), ukuran sama dengan tombol lain
//    private void gayaTombolSekunder(Button tombol) {
//        tombol.setMaxWidth(Double.MAX_VALUE);
//        tombol.setMinHeight(TINGGI_TOMBOL);
//        tombol.setPrefHeight(TINGGI_TOMBOL);
//        tombol.setStyle("-fx-background-color: #F1E6DA; -fx-text-fill: " + COKLAT_TUA + "; "
//                + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand;");
//    }
//
//    // ListView dengan baris selang-seling dan warna karamel untuk item terpilih
//    private <T> void gayaList(ListView<T> list, Function<T, String> teks) {
//        list.setStyle("-fx-background-color: white; -fx-background-radius: 8; "
//                + "-fx-border-color: " + GARIS_INPUT + "; -fx-border-radius: 8;");
//        list.setCellFactory(l -> new ListCell<T>() {
//
//            private void terapkanGaya() {
//                if (isEmpty()) {
//                    setStyle("-fx-background-color: transparent;");
//                } else if (isSelected()) {
//                    setStyle("-fx-background-color: " + KARAMEL + "; -fx-text-fill: white; "
//                            + "-fx-padding: 9 12; -fx-background-radius: 6;");
//                } else {
//                    String latar = (getIndex() % 2 == 0) ? "white" : KRIM_MUDA;
//                    setStyle("-fx-background-color: " + latar + "; -fx-text-fill: " + COKLAT_TUA + "; "
//                            + "-fx-padding: 9 12;");
//                }
//            }
//
//            @Override
//            protected void updateItem(T item, boolean kosong) {
//                super.updateItem(item, kosong);
//                setText(kosong || item == null ? null : teks.apply(item));
//                terapkanGaya();
//            }
//
//            @Override
//            public void updateSelected(boolean terpilih) {
//                super.updateSelected(terpilih);
//                terapkanGaya();
//            }
//        });
//    }
//
//    // =====================================================================
//    //                    METODE UNTUK CONTROLLER (PUBLIK)
//    // =====================================================================
//
//    public Parent getRoot() {
//        return root;
//    }
//
//    // ----- Memasang data (daftar) ke tampilan -----
//    public void setDaftarMenu(ObservableList<Menu> daftar) {
//        listMenu.setItems(daftar);
//    }
//
//    public void setItemKeranjang(ObservableList<ItemPesanan> daftar) {
//        listKeranjang.setItems(daftar);
//    }
//
//    // ----- Ringkasan pesanan -----
//    public void tampilkanRingkasan(String pelanggan, String idPesanan, String status,
//            int jumlahItem, String total) {
//        pelangganInfo.setText(pelanggan);
//        idInfo.setText(idPesanan);
//        statusInfo.setText(status);
//        itemInfo.setText(String.valueOf(jumlahItem));
//        totalLabel.setText(total);
//    }
//
//    // ----- Struk -----
//    public void setStruk(String teks) {
//        strukArea.setText(teks);
//    }
//
//    public void clearStruk() {
//        strukArea.clear();
//    }
//
//    // ----- Form -----
//    public void kunciDataPelanggan(boolean kunci) {
//        namaField.setDisable(kunci);
//        emailField.setDisable(kunci);
//    }
//
//    public void kosongkanForm() {
//        namaField.clear();
//        emailField.clear();
//        catatanField.clear();
//        uangField.clear();
//        tandaiError(namaField, false);
//        tandaiError(emailField, false);
//        tandaiError(uangField, false);
//        kunciDataPelanggan(false);
//    }
//
//    // Mengatur tombol sesuai status penyimpanan dan pesanan pelanggan
//    public void aturTombolPelanggan(boolean dataTersimpan, boolean pesananAktif) {
//        btnSimpanPelanggan.setDisable(dataTersimpan || pesananAktif);
//        btnResetPelanggan.setDisable(dataTersimpan || pesananAktif);
//        btnHapusPelanggan.setDisable(!dataTersimpan || pesananAktif);
//    }
//    
//    // Mengosongkan hanya kolom data pelanggan (tanpa mengubah data pesanan)
//    public void kosongkanDataPelanggan() {
//        namaField.clear();
//        emailField.clear();
//        tandaiError(namaField, false);
//        tandaiError(emailField, false);
//        kunciDataPelanggan(false);
//    }
//    
//    // Border merah jika tidak valid, kembali normal jika valid
//    public void tandaiError(TextField tf, boolean error) {
//        tf.setStyle(error ? GAYA_FIELD_ERROR : GAYA_FIELD);
//    }
//
//    // ----- Pesan status (info / sukses / error) -----
//    // ----- Notifikasi Pop-up -----
//    
//    public void setStatusInfo(String pesan) {
//        tampilkanNotifikasi(pesan, "info");
//    }
//
//    public void setStatusSukses(String pesan) {
//        tampilkanNotifikasi(pesan, "sukses");
//    }
//
//    public void setStatusError(String pesan) {
//        tampilkanNotifikasi(pesan, "error");
//    }
//
//    private void tampilkanNotifikasi(String pesan, String tipe) {
//
//        if (pesan == null || pesan.trim().isEmpty()) {
//        return;
//    }
//
//    // Tutup notifikasi sebelumnya jika masih tampil
//    if (popupAktif != null) {
//        popupAktif.hide();
//    }
//
//    if (timerPopup != null) {
//        timerPopup.stop();
//    }
//
//    Label notifikasi = new Label(pesan);
//    notifikasi.setWrapText(true);
//    notifikasi.setMaxWidth(340);
//    notifikasi.setPadding(new Insets(14, 20, 14, 20));
//
//    String warnaLatar;
//    String warnaTeks;
//
//    switch (tipe) {
//        case "sukses":
//            warnaLatar = "#E8F5E9";
//            warnaTeks = "#2E7D32";
//            break;
//
//        case "error":
//            warnaLatar = "#FDECEA";
//            warnaTeks = "#C62828";
//            break;
//
//        default:
//            warnaLatar = "#FFF3E0";
//            warnaTeks = "#6F4E37";
//            break;
//    }
//
//    notifikasi.setStyle(
//        "-fx-background-color: " + warnaLatar + ";" +
//        "-fx-text-fill: " + warnaTeks + ";" +
//        "-fx-font-size: 13px;" +
//        "-fx-font-weight: bold;" +
//        "-fx-background-radius: 10;" +
//        "-fx-border-radius: 10;" +
//        "-fx-border-color: " + warnaTeks + ";" +
//        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.20), 12, 0, 0, 3);"
//    );
//
//    popupAktif = new Popup();
//    popupAktif.getContent().add(notifikasi);
//    popupAktif.setAutoHide(true);
//
//    Window window = root.getScene() == null
//            ? null : root.getScene().getWindow();
//
//    if (window == null || !window.isShowing()) {
//        return;
//    }
//
//    popupAktif.show(window);
//
//    Bounds batas = root.localToScreen(root.getBoundsInLocal());
//
//    if (batas != null) {
//        popupAktif.setX(
//            batas.getMaxX() - notifikasi.getWidth() - 24
//        );
//        popupAktif.setY(batas.getMinY() + 24);
//    }
//
//    // Notifikasi hilang otomatis setelah 3 detik
//    timerPopup = new PauseTransition(Duration.seconds(3));
//
//    timerPopup.setOnFinished(event -> {
//        if (popupAktif != null) {
//            popupAktif.hide();
//            popupAktif = null;
//        }
//    });
//
//    timerPopup.play();
//    }   
//
//    private void aturStatus(String pesan, String warnaTeks, String warnaLatar) {
//        statusLabel.setText(pesan);
//        statusLabel.setStyle("-fx-text-fill: " + warnaTeks + "; -fx-background-color: " + warnaLatar + "; "
//                + "-fx-background-radius: 8; -fx-padding: 9; -fx-font-weight: bold;");
//    }
//
//    // ----- Dialog -----
//    public void tampilkanAlert(Alert.AlertType type, String judul, String pesan) {
//        Alert alert = new Alert(type);
//        alert.setTitle(judul);
//        alert.setHeaderText(null);
//        alert.setContentText(pesan);
//        alert.showAndWait();
//    }
//
//    // Dialog konfirmasi: true jika pengguna menekan OK
//    public boolean konfirmasi(String judul, String pesan) {
//        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, pesan, ButtonType.OK, ButtonType.CANCEL);
//        alert.setTitle(judul);
//        alert.setHeaderText(null);
//        return alert.showAndWait().filter(tombol -> tombol == ButtonType.OK).isPresent();
//    }
//
//    // ----- Getter komponen (dipakai Controller untuk memasang event) -----
//    public TextField getNamaField() {
//        return namaField;
//    }
//
//    public TextField getEmailField() {
//        return emailField;
//    }
//
//    public TextField getCatatanField() {
//        return catatanField;
//    }
//
//    public TextField getUangField() {
//        return uangField;
//    }
//
//    public Spinner<Integer> getJumlahSpinner() {
//        return jumlahSpinner;
//    }
//
//    public ComboBox<String> getMetodeBox() {
//        return metodeBox;
//    }
//
//    public ListView<Menu> getListMenu() {
//        return listMenu;
//    }
//
//    public ListView<ItemPesanan> getListKeranjang() {
//        return listKeranjang;
//    }
//
//    public Button getBtnTambah() {
//        return btnTambah;
//    }
//
//    public Button getBtnHapus() {
//        return btnHapus;
//    }
//
//    public Button getBtnBayar() {
//        return btnBayar;
//    }
//
//    public Button getBtnBatal() {
//        return btnBatal;
//    }
//
//    public Button getBtnBersihkan() {
//        return btnBersihkan;
//    }
//    
//    public Button getBtnSimpanPelanggan() {
//        return btnSimpanPelanggan;
//    }
//
//    public Button getBtnResetPelanggan() {
//        return btnResetPelanggan;
//    }
//
//    public Button getBtnHapusPelanggan() {
//        return btnHapusPelanggan;
//    }
//    
//    
//}
