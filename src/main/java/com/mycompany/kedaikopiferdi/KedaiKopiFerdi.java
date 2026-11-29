/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.kedaikopiferdi;

import com.mycompany.kedaikopiferdi.Model.*;
import com.mycompany.kedaikopiferdi.Model.Menu;
import com.mycompany.kedaikopiferdi.Payment.*;

// Menambahkan Import 
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;

// JavaFX
import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Main class - KedaiKopiFerdi
 * Berisi demo console (konsep OOP) dan tampilan GUI JavaFX.
 */
public class KedaiKopiFerdi extends Application {

    // Demo console dulu, lalu buka GUI
    public static void main(String[] args) {
        demoConsole();
        Application.launch(KedaiKopiFerdi.class, args);
    }

    public static void demoConsole() {

        System.out.println("==================================");
        System.out.println("  DAFTAR MENU KEDAI KOPI FERDI  ");
        System.out.println("==================================\n");

        // 1. Instantiation object Menu (Minuman, Makanan, Snack)
        Minuman latte = new Minuman("M001", "Latte", 18000,
                "Perpaduan espresso bold dengan susu creamy yang lembut, menciptakan latte dengan rasa seimbang, smooth, dan bikin ingin kembali lagi.",
                "Large", "Dingin");
        Minuman cappuccino = new Minuman("M002", "Cappuccino", 22000,
                "Espresso dengan foam susu lembut", "Normal", "Panas");
        Minuman americano = new Minuman("M003", "Americano", 15000,
                "Espresso yang dipadukan dengan air panas, menghasilkan cita rasa kopi yang kuat dan khas.",
                "Large", "Dingin");
        Minuman airmineral = new Minuman("M004", "Air Mineral", 10000,
                "Air Mineral", "Normal", "Dingin");
        Minuman matchaLatte = new Minuman("M005", "Matcha Latte", 24000,
                "Teh matcha dengan susu creamy", "Large", "Dingin");
        Minuman chocolate = new Minuman("M006", "Chocolate", 20000,
                "Minuman coklat hangat yang lezat", "Normal", "Panas");
        Minuman montBlanc = new Minuman("M007", "Mont Blanc", 28000,
                "Minuman kopi dengan perpaduan espresso dan cream chestnut yang lembut",
                "Normal", "Dingin");
        Makanan sandwich = new Makanan("F001", "Sandwich Telur", 20000,
                "Roti isi telur dan sayuran segar");
        Makanan nasigorengayam = new Makanan("F002", "Nasi Goreng Ayam", 28000,
                "Nasi goreng gurih dengan bumbu khas, potongan ayam empuk, dan telur yang berpadu sempurna.");
        Makanan ayamkarage = new Makanan("F003", "Ayam Karage", 26000,
                "Potongan ayam yang dibumbui khas, dilapisi tepung renyah, lalu digoreng hingga keemasan dengan tekstur crispy di luar dan juicy di dalam.");
        Makanan chickenKatsu = new Makanan("F004", "Chicken Katsu", 30000,
                "Ayam katsu dengan nasi dan saus");
        Snack mixplatter = new Snack("S001", "Mix Platter", 32000,
                "Beragam camilan lezat dalam satu sajian! Perpaduan rasa gurih, renyah, dan nikmat yang pas untuk menemani waktu santai dan berbagi bersama orang terdekat.");
        Snack cheesecake = new Snack("S002", "Cheese Cake", 28000,
                "Cheesecake lembut dan creamy dengan cita rasa keju yang gurih, manis yang pas, dan tekstur lumer di mulut.");
        Snack pisangGoreng = new Snack("S003", "Pisang Goreng Coklat", 15000,
                "Pisang goreng crispy dengan topping coklat");
        Snack frenchFries = new Snack("S004", "French Fries", 16000,
                "Kentang goreng renyah dengan bumbu");

        // Tampilkan data menu dari objek (lewat getter)
        Menu[] semuaMenu = {
            latte, cappuccino, americano, airmineral, matchaLatte, chocolate, montBlanc, 
            sandwich, nasigorengayam, ayamkarage, chickenKatsu,
            mixplatter, cheesecake, pisangGoreng, frenchFries
        };

        for (Menu m : semuaMenu) {
            System.out.println("Menu berhasil ditambahkan:");
            System.out.println("ID Menu   : " + m.getIdMenu());
            System.out.println("Nama      : " + m.getNamaMenu());
            System.out.println("Harga     : " + formatRupiah(m.getHarga()));
            if (m instanceof Minuman) {
                Minuman minuman = (Minuman) m;
                System.out.println("Ukuran    : " + minuman.getUkuran());
                System.out.println("Suhu      : " + minuman.getSuhu());
            } else {
                System.out.println("Deskripsi : " + m.getDeskripsi());
            }
            System.out.println("------------------------------------------------------");
        }
        System.out.println("Total menu berhasil dibuat: " + semuaMenu.length + " menu");
        System.out.println("------------------------------------------------------");

        // 2. Instantiation object Staff
        judul("DATA STAFF");
        Staff kasir1 = new Staff("ST001", "Mavelyn", "Pagi", "Kasir");
        Staff kasir2 = new Staff("ST002", "Mairyn", "Siang", "Kasir");
        Staff barista1 = new Staff("ST003", "Charles", "Malam", "Barista");
        Staff barista2 = new Staff("ST004", "Paulina", "Pagi", "Barista");
        Staff kasir3 = new Staff("ST005", "Zara", "Siang", "Kasir");

        Staff[] daftarStaff = {kasir1, kasir2, barista1, barista2, kasir3};

        int noStaff = 1;
        for (Staff s : daftarStaff) {
            System.out.println("Staff " + noStaff + " berhasil ditambahkan");
            System.out.println("ID      : " + s.getIdStaff());
            System.out.println("Nama    : " + s.getNama());
            System.out.println("Shift   : " + s.getShift());
            System.out.println("Jabatan : " + s.getRole());
            System.out.println("------------------------------");
            noStaff++;
        }
        System.out.println("Total Staff: " + daftarStaff.length + " staff");
        System.out.println("=================================");

        // 3. Instantiation object Pelanggan
        judul("DATA PELANGGAN");
        Pelanggan pelanggan1 = new Pelanggan("C001", "Ferdi", "ferdi7@gmail.com");
        Pelanggan pelanggan2 = new Pelanggan("C002", "Zavyn", "zavyn12@gmail.com");
        Pelanggan pelanggan3 = new Pelanggan("C003", "Jezmavy", "jezm17@gmail.com");
        Pelanggan pelanggan4 = new Pelanggan("C004", "Florinda", "florin19@gmail.com");
        Pelanggan pelanggan5 = new Pelanggan("C005", "Usman", "usman20@gmail.com");

        Pelanggan[] daftarPelanggan = {
            pelanggan1, pelanggan2, pelanggan3, pelanggan4, pelanggan5
        };

        for (Pelanggan p : daftarPelanggan) {
            System.out.println("Pelanggan berhasil terdaftar:");
            System.out.println("ID    : " + p.getIdPelanggan());
            System.out.println("Nama  : " + p.getNama());
            System.out.println("Email : " + p.getEmail());
            System.out.println("------------------------------");
        }
        System.out.println("Total Pelanggan: " + daftarPelanggan.length + " pelanggan");
        System.out.println("----------------------------------");

        // 4. Staff membuatkan Pesanan baru untuk Pelanggan
        judul("MEMBUAT PESANAN");
        Pesanan pesanan1 = kasir1.buatPesanan("OR001", "2026-07-27", pelanggan1);

        System.out.println("Kasir           : " + kasir1.getNama());
        System.out.println("Pelanggan       : " + pesanan1.getPelanggan().getNama());
        System.out.println("ID Pesanan      : " + pesanan1.getIdPesanan());
        System.out.println("Tanggal Pesanan : " + pesanan1.getTanggal());
        System.out.println("Status Pesanan  : " + pesanan1.getStatus());
        garis();

        // 5. Instantiation ItemPesanan lalu ditambahkan ke Pesanan
        judul("MENAMBAHKAN ITEM PESANAN");
        pesanan1.tambahItem(new ItemPesanan(latte, 2, "extra shot"));
        pesanan1.tambahItem(new ItemPesanan(airmineral, 2, ""));
        pesanan1.tambahItem(new ItemPesanan(sandwich, 1, ""));
        pesanan1.tambahItem(new ItemPesanan(pisangGoreng, 2, ""));
        tampilkanItem(pesanan1);
        garis();

        // Staff menerima pesanan, lalu cetak detail sebelum bayar
        judul("KONFIRMASI PESANAN");
        kasir1.terimaPesanan(pesanan1);
        pesanan1.cetakDetail();

        // 6. Pembayaran tunai (Pembayaran = parent dari PembayaranTunai/QRIS)
        judul("PEMBAYARAN TUNAI");
        Pembayaran pembayaran = new PembayaranTunai("P001", pesanan1, 112000);

        System.out.println("ID Pembayaran : " + pembayaran.getIdPembayaran());
        System.out.println("Metode        : " + pembayaran.getMetode());
        System.out.println("Total Tagihan : " + formatRupiah(pembayaran.getTotalBayar()));

        boolean berhasil1 = pembayaran.prosesPembayaran(pembayaran.getTotalBayar());
        if (berhasil1) {
            pembayaran.cetakStruk();
            kasir1.konfirmasiPembayaran(pesanan1);
            System.out.println("Status pesanan : " + pesanan1.getStatus());
        } else {
            System.out.println("Pembayaran gagal, pesanan tetap berstatus: " + pesanan1.getStatus());
        }
        garis();

        // 7. Pesanan kedua dengan pembayaran QRIS
        judul("PESANAN KEDUA");
        Pesanan pesanan2 = pelanggan2.buatPesanan("OR002", "2026-07-29");
        pesanan2.tambahItem(new ItemPesanan(cappuccino, 2, ""));

        System.out.println("Pelanggan       : " + pesanan2.getPelanggan().getNama());
        System.out.println("ID Pesanan      : " + pesanan2.getIdPesanan());
        System.out.println("Tanggal Pesanan : " + pesanan2.getTanggal());
        tampilkanItem(pesanan2);

        Pembayaran pembayaran2 = new PembayaranQRIS("P002", pesanan2, "QR162783");
        System.out.println("\nID Pembayaran : " + pembayaran2.getIdPembayaran());
        System.out.println("Metode        : " + pembayaran2.getMetode());
        System.out.println("Total Tagihan : " + formatRupiah(pembayaran2.getTotalBayar()));

        boolean berhasil2 = pembayaran2.prosesPembayaran(pembayaran2.getTotalBayar());
        if (berhasil2) {
            pembayaran2.cetakStruk();
            kasir2.konfirmasiPembayaran(pesanan2);
        }
        garis();

        // 8. Riwayat pesanan pelanggan
        judul("RIWAYAT PESANAN PELANGGAN");
        pelanggan1.lihatRiwayat();
        pelanggan2.lihatRiwayat();

        garis();
        System.out.println("    TERIMA KASIH TELAH BERKUNJUNG");
        System.out.println("          KEDAI KOPI FERDI");
        garis();

        // 9. Simulasi Encapsulation: Getter, Setter Valid & Invalid
        judul("ENCAPSULATION: GETTER & SETTER");

        // Email: data valid
        System.out.println("[Email " + pelanggan1.getNama() + "]");
        System.out.println("Email awal     : " + pelanggan1.getEmail());
        pelanggan1.setEmail("ferdi7@gmail.com");
        System.out.println("Setelah diubah : " + pelanggan1.getEmail() + "  (data valid)");

        // Email: data tidak valid (ditolak oleh validasi di setter)
        System.out.println("\n[Email " + pelanggan2.getNama() + "]");
        System.out.println("Email awal     : " + pelanggan2.getEmail());
        System.out.println("Mencoba mengubah ke: \"Zavyn format email tidak valid\"");
        pelanggan2.setEmail("Zavyn format email tidak valid");
        System.out.println("Email sekarang : " + pelanggan2.getEmail() + "  (data invalid)");

        // Harga: data valid
        System.out.println("\n[Harga " + latte.getNamaMenu() + "]");
        System.out.println("Harga awal     : " + formatRupiah(latte.getHarga()));
        latte.setHarga(20000);
        System.out.println("Setelah diubah : " + formatRupiah(latte.getHarga()) + "  (data valid)");
        latte.setHarga(18000);
        System.out.println("Dikembalikan   : " + formatRupiah(latte.getHarga()));
        System.out.println("(Harga tidak valid didemokan di bagian Exception Handling)");
        garis();

        // 10. Inheritance, Overriding, Polymorphism, Abstraction
        judul("INHERITANCE, OVERRIDING & POLYMORPHISM");
        // Semua objek disimpan di tipe parent Menu
        // tetapi hasil method menyesuaikan tipe aslinya.

        Menu[] daftarMenu = {
            latte, sandwich, mixplatter, pisangGoreng
        };

        for (Menu m : daftarMenu) {
            System.out.println(m.getNamaMenu());
            System.out.println("  Kategori    : " + m.getKategoriTampilan());
            System.out.println("  Harga dasar : " + formatRupiah(m.getHarga()));
            System.out.println("  Harga akhir : " + formatRupiah(m.hitungHarga()));
        }
        garis();

        // Overloading hitungHarga()
        judul("OVERLOADING");
        System.out.println("hitungHarga()   -> 1 Latte : " + formatRupiah(latte.hitungHarga()));
        System.out.println("hitungHarga(3)  -> 3 Air Mineral : " + formatRupiah(airmineral.hitungHarga(3)));

        // Overloading tambahItem(): 3 versi parameter
        Pesanan pesanan3 = pelanggan3.buatPesanan("OR003", "2026-09-06");

        // Versi 1: tambahItem(ItemPesanan)
        pesanan3.tambahItem(new ItemPesanan(cappuccino, 1, "less sugar"));
        // Versi 2: tambahItem(Menu, int)
        pesanan3.tambahItem(sandwich, 2);
        // Versi 3: tambahItem(Menu, int, String)
        pesanan3.tambahItem(pisangGoreng, 2, "tanpa coklat");

        pesanan3.cetakDetail();
        garis();

        // 11. Exception Handling (try-catch-finally)
        judul("EXCEPTION HANDLING");

        // Skenario 1: jumlah item tidak valid (IllegalArgumentException)
        try {
            Pesanan pesananTest = pelanggan4.buatPesanan("OR004", "2026-09-07");
            pesananTest.tambahItem(new ItemPesanan(nasigorengayam, -2, ""));
            System.out.println("Hasil : item berhasil ditambahkan");
        } catch (IllegalArgumentException e) {
            System.out.println("Hasil: " + e.getMessage());
        } finally {
            System.out.println("Skenario 1 selesai.");
            garis();
        }

        // Skenario 2: pembayaran untuk pesanan kosong (IllegalStateException)
        try {
            Pesanan pesananKosong = pelanggan4.buatPesanan("OR005", "2026-09-08");
            Payable bayarKosong = new PembayaranTunai("P003", pesananKosong, 50000);
            bayarKosong.prosesPembayaran(pesananKosong.hitungTotal());
            System.out.println("Hasil : pembayaran diproses");
        } catch (IllegalStateException e) {
            System.out.println("Hasil: " + e.getMessage());
        } finally {
            System.out.println("Skenario 2 selesai.");
            garis();
        }

        // Skenario 3: input harga menu (valid dan tidak valid)
        System.out.println("Harga awal: " + formatRupiah(latte.getHarga()) + "\n");

        String[] inputHarga = {"18000", "-5000"};

        for (String input : inputHarga) {
            System.out.println("Input harga : " + input);
            try {
                double hargaBaru = Double.parseDouble(input.trim());
                latte.setHarga(hargaBaru);
                System.out.println("Hasil       : BERHASIL, harga menjadi " + formatRupiah(latte.getHarga()));
            } catch (IllegalArgumentException e) {
                System.out.println("Hasil       : DITOLAK | " + e.getMessage());
            } finally {
                System.out.println("Harga saat ini: " + formatRupiah(latte.getHarga()));
                garis();
            }
        }

        // 12. Collection Framework: ArrayList & HashMap
        judul("COLLECTION: ARRAYLIST");

        // ArrayList: daftar berurutan, ukuran bisa bertambah/berkurang
        ArrayList<Menu> listMenu = new ArrayList<>();
        listMenu.add(latte);
        listMenu.add(airmineral);
        listMenu.add(sandwich);
        listMenu.add(pisangGoreng);
        System.out.println("Jumlah menu awal   : " + listMenu.size());
        System.out.println("Menu pertama       : " + listMenu.get(0).getNamaMenu());

        listMenu.add(mixplatter);                 // tambah data
        listMenu.remove(sandwich);                // hapus data
        System.out.println("Setelah add/remove : " + listMenu.size() + " menu");
        System.out.println("Ada Latte?         : " + listMenu.contains(latte));
        System.out.println("Ada Air Mineral?   : " + listMenu.contains(airmineral));

        System.out.println("\nIsi listMenu:");
        int noList = 1;
        for (Menu m : listMenu) {
            System.out.println(" " + noList + ". " + m.getNamaMenu() + " - " + formatRupiah(m.hitungHarga()));
            noList++;
        }

        // ArrayList di dalam class Pesanan (daftarItemPesanan)
        System.out.println("\nItem di pesanan " + pesanan3.getIdPesanan() + " : "
                + pesanan3.getDaftarItemPesanan().size() + " item");
        garis();

        judul("COLLECTION: HASHMAP");

        // HashMap: pasangan key-value, key harus unik. Key = idMenu, Value = objek Menu
        HashMap<String, Menu> katalogMenu = new HashMap<>();
        for (Menu m : semuaMenu) {
            katalogMenu.put(m.getIdMenu(), m);
        }
        System.out.println("Jumlah menu di katalog : " + katalogMenu.size());

        // Cari data cepat lewat key
        String idCari = "F002";
        Menu hasilCari = katalogMenu.get(idCari);
        if (hasilCari != null) {
            System.out.println("Cari ID " + idCari + "         : " + hasilCari.getNamaMenu()
                    + " (" + formatRupiah(hasilCari.hitungHarga()) + ")");
        }
        System.out.println("ID A001 ada?         : " + katalogMenu.containsKey("A001"));

        // Hapus berdasarkan key
        katalogMenu.remove("S002");
        System.out.println("Setelah hapus S002   : " + katalogMenu.size() + " menu");

        // Menampilkan seluruh isi HashMap
        System.out.println("\nIsi katalogMenu:");
        for (Map.Entry<String, Menu> entry : katalogMenu.entrySet()) {
            System.out.println(" " + entry.getKey() + " -> " + entry.getValue().getNamaMenu());
        }

        // HashMap kedua: menghitung total porsi terjual per menu dari semua pesanan
        HashMap<String, Integer> terjual = new HashMap<>();
        Pesanan[] semuaPesanan = {pesanan1, pesanan2, pesanan3};

        for (Pesanan ps : semuaPesanan) {
            for (ItemPesanan item : ps.getDaftarItemPesanan()) {
                String namaMenu = item.getMenu().getNamaMenu();
                terjual.put(namaMenu, terjual.getOrDefault(namaMenu, 0) + item.getJumlah());
            }
        }

        // Menghitung total item pesanan yang sudah terjual
        System.out.println("\nTotal porsi terjual per menu:");
        for (Map.Entry<String, Integer> entry : terjual.entrySet()) {
            System.out.println(" " + entry.getKey() + " : " + entry.getValue() + " porsi");
        }
        garis();

        // 13. File I/O, Stream, Serialization & Deserialization
        ArrayList<Pesanan> dataPesanan = new ArrayList<>();
        dataPesanan.add(pesanan1);
        dataPesanan.add(pesanan2);
        dataPesanan.add(pesanan3);

        // ---------- A. File I/O dengan Character Stream (file teks) ----------
        judul("FILE I/O: MENULIS FILE TEKS");
        String fileLaporan = "laporan_pesanan.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileLaporan))) {
            writer.write("LAPORAN PESANAN KEDAI KOPI FERDI");
            writer.newLine();
            writer.write("==================================");
            writer.newLine();
            for (Pesanan ps : dataPesanan) {
                writer.write(ps.getIdPesanan() + " | " + ps.getPelanggan().getNama()
                        + " | " + ps.getTanggal() + " | " + ps.getStatus()
                        + " | " + formatRupiah(ps.hitungTotal()));
                writer.newLine();
            }
            System.out.println("Laporan berhasil ditulis ke file: " + fileLaporan);
        } catch (IOException e) {
            System.out.println("Gagal menulis file: " + e.getMessage());
        }

        judul("FILE I/O: MEMBACA FILE TEKS");
        try (BufferedReader reader = new BufferedReader(new FileReader(fileLaporan))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                System.out.println(" " + baris);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }

        // Skenario error: membaca file yang tidak ada
        System.out.println("\nMencoba membaca file yang tidak ada:");
        try (BufferedReader reader = new BufferedReader(new FileReader("file_tidak_ada.txt"))) {
            System.out.println(reader.readLine());
        } catch (IOException e) {
            System.out.println("Hasil : DITOLAK -> file tidak ditemukan");
        } finally {
            garis();
        }

        // ---------- B. Serialization dengan Byte Stream (file biner) ----------
        judul("SERIALIZATION: MENYIMPAN OBJEK KE FILE");
        String fileData = "data_pesanan.ser";

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileData))) {
            out.writeObject(dataPesanan);
            System.out.println("Berhasil menyimpan " + dataPesanan.size()
                    + " objek Pesanan ke file: " + fileData);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan objek: " + e.getMessage());
        }

        // ---------- C. Deserialization: objek dibaca kembali dari file ----------
        judul("DESERIALIZATION: MEMBACA OBJEK DARI FILE");

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileData))) {
            @SuppressWarnings("unchecked")
            ArrayList<Pesanan> pesananPulih = (ArrayList<Pesanan>) in.readObject();

            System.out.println("Berhasil memuat " + pesananPulih.size() + " objek Pesanan dari file\n");
            for (Pesanan ps : pesananPulih) {
                System.out.println(ps.getIdPesanan() + " | " + ps.getPelanggan().getNama()
                        + " | " + ps.getDaftarItemPesanan().size() + " item"
                        + " | " + formatRupiah(ps.hitungTotal()));
            }

            // Objek hasil baca adalah SALINAN baru, bukan objek yang sama
            System.out.println("\nObjek hasil baca sama dengan objek asli? "
                    + (pesananPulih.get(0) == pesanan1));
            System.out.println("Isi datanya sama?                        "
                    + pesananPulih.get(0).getIdPesanan().equals(pesanan1.getIdPesanan()));
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Gagal memuat objek: " + e.getMessage());
        }
        garis();
    } // Method demoConsole()

    private static String formatRupiah(double angka) {
        return Menu.formatRupiah(angka);
    }

    private static void judul(String teks) {
        System.out.println("\n===== " + teks + " =====");
    }

    private static void garis() {
        System.out.println("--------------------------------------");
    }

    // Menampilkan item dari objek Pesanan lewat getter
    private static void tampilkanItem(Pesanan pesanan) {
        for (ItemPesanan item : pesanan.getDaftarItemPesanan()) {
            String catatan = (item.getCatatan() == null || item.getCatatan().isEmpty())
                    ? "" : " (" + item.getCatatan() + ")";
            System.out.println(" " + item.getJumlah() + "x "
                    + item.getMenu().getNamaMenu() + catatan + " ditambahkan");
        }
        System.out.println("Total jenis item: " + pesanan.getDaftarItemPesanan().size() + " item");
    }

    
    // BAGIAN JAVAFX (GUI)
    
    
    // Data pesanan yang sedang dibuat di GUI
    private Pesanan fxPesananAktif;
    private int fxNomorTransaksi = 1;
    private final ObservableList<ItemPesanan> fxItemKeranjang = FXCollections.observableArrayList();

    // Controls yang diakses dari banyak method
    private ListView<Menu> fxListMenu;
    private ListView<ItemPesanan> fxListKeranjang;
    private Spinner<Integer> fxJumlah;
    private TextField fxNama, fxEmail, fxCatatan, fxUang;
    private ComboBox<String> fxMetode;
    private Label fxTotal, fxPesan;
    private Button fxBtnHapus, fxBtnBayar;
    private TextArea fxStruk;

    // ===== STAGE: jendela utama =====
    @Override
    public void start(Stage stage) {

        // ===== LAYOUT utama: BorderPane (atas, kiri, tengah, kanan) =====
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(12));
        root.setTop(buatHeaderFX());
        root.setLeft(buatPanelMenuFX());
        root.setCenter(buatPanelKeranjangFX());
        root.setRight(buatPanelPembayaranFX());

        // ===== SCENE: isi jendela =====
        Scene scene = new Scene(root, 1050, 580);

        stage.setTitle("Kedai Kopi Ferdi");
        stage.setScene(scene);
        stage.show();
    }

    // ===== Header: HBox berisi Label =====
    private HBox buatHeaderFX() {
        Label judulApp = new Label("KEDAI KOPI FERDI");
        judulApp.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");
        Label sub = new Label("Sistem Informasi Pemesanan Coffee Shop");

        HBox header = new HBox(12, judulApp, sub);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(0, 0, 10, 0));
        return header;
    }

    // ===== Panel kiri: FORM INPUT pelanggan + pilih menu =====
    private VBox buatPanelMenuFX() {
        fxNama = new TextField();
        fxNama.setPromptText("Nama pelanggan");
        fxEmail = new TextField();
        fxEmail.setPromptText("Email pelanggan");

        // EVENT HANDLING: validasi real-time saat user mengetik
        fxNama.textProperty().addListener((obs, lama, baru) ->
            tandaiErrorFX(fxNama, !baru.trim().isEmpty() && !namaValid(baru.trim())));
        fxEmail.textProperty().addListener((obs, lama, baru) ->
            tandaiErrorFX(fxEmail, !baru.trim().isEmpty() && !emailValid(baru.trim())));

        fxListMenu = new ListView<>(buatDaftarMenuFX());
        fxListMenu.setPrefHeight(200);
        fxListMenu.setCellFactory(lv -> new ListCell<Menu>() {
            @Override
            protected void updateItem(Menu m, boolean kosong) {
                super.updateItem(m, kosong);
                setText(kosong || m == null ? null
                        : m.getNamaMenu() + "  -  " + formatRupiah(m.hitungHarga()));
            }
        });

        // EVENT HANDLING: klik dua kali pada menu langsung menambah ke keranjang
        fxListMenu.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) {
                tambahItemFX();
            }
        });

        fxJumlah = new Spinner<>(1, 20, 1);
        fxJumlah.setEditable(true);
        fxCatatan = new TextField();
        fxCatatan.setPromptText("contoh: less sugar");

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.add(new Label("Jumlah"), 0, 0);
        form.add(fxJumlah, 1, 0);
        form.add(new Label("Catatan"), 0, 1);
        form.add(fxCatatan, 1, 1);

        Button btnTambah = new Button("Tambah ke Keranjang");
        btnTambah.setMaxWidth(Double.MAX_VALUE);
        btnTambah.setOnAction(e -> tambahItemFX());

        // Label untuk pesan validasi / informasi
        fxPesan = new Label();
        fxPesan.setWrapText(true);

        VBox panel = new VBox(8,
            new Label("Data Pelanggan"), fxNama, fxEmail,
            new Label("Pilih Menu (klik 2x untuk menambah)"), fxListMenu,
            form, btnTambah, fxPesan);
        panel.setPrefWidth(320);
        panel.setPadding(new Insets(0, 12, 0, 0));
        return panel;
    }

    // ===== Panel tengah: keranjang =====
    private VBox buatPanelKeranjangFX() {
        fxListKeranjang = new ListView<>(fxItemKeranjang);

        fxBtnHapus = new Button("Hapus Item Terpilih");
        fxBtnHapus.setDisable(true);   // aktif hanya jika ada item yang dipilih
        fxBtnHapus.setOnAction(e -> hapusItemFX());

        // EVENT HANDLING: tombol Hapus aktif/nonaktif mengikuti item yang dipilih
        fxListKeranjang.getSelectionModel().selectedItemProperty().addListener(
            (obs, lama, baru) -> fxBtnHapus.setDisable(baru == null));

        fxTotal = new Label("Total: Rp0");
        fxTotal.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        VBox panel = new VBox(8, new Label("Keranjang"), fxListKeranjang, fxBtnHapus, fxTotal);
        VBox.setVgrow(fxListKeranjang, Priority.ALWAYS);
        return panel;
    }

    // ===== Panel kanan: pembayaran =====
    private VBox buatPanelPembayaranFX() {
        fxMetode = new ComboBox<>(FXCollections.observableArrayList("Tunai", "QRIS"));
        fxMetode.setValue("Tunai");
        fxMetode.setMaxWidth(Double.MAX_VALUE);

        fxUang = new TextField();
        fxUang.setPromptText("Masukkan Nominal Uang diterima");

        // EVENT HANDLING: kolom uang hanya aktif untuk metode Tunai
        fxMetode.setOnAction(e -> {
            boolean tunai = "Tunai".equals(fxMetode.getValue());
            fxUang.setDisable(!tunai);
            if (!tunai) {
                fxUang.clear();
                tandaiErrorFX(fxUang, false);
            }
        });

        // VALIDASI INPUT: kolom uang hanya menerima angka
        fxUang.textProperty().addListener((obs, lama, baru) -> {
            if (!baru.matches("\\d*")) {
                fxUang.setText(lama);
            } else {
                tandaiErrorFX(fxUang, false);
            }
        });

        // EVENT HANDLING: tekan Enter di kolom uang = klik Bayar
        fxUang.setOnAction(e -> bayarFX());

        fxBtnBayar = new Button("Bayar");
        fxBtnBayar.setMaxWidth(Double.MAX_VALUE);
        fxBtnBayar.setOnAction(e -> bayarFX());
        // Tombol Bayar otomatis nonaktif selama keranjang kosong
        fxBtnBayar.disableProperty().bind(Bindings.isEmpty(fxItemKeranjang));

        Button btnBatal = new Button("Batalkan Pesanan");
        btnBatal.setMaxWidth(Double.MAX_VALUE);
        // EVENT HANDLING: dialog konfirmasi sebelum membatalkan
        btnBatal.setOnAction(e -> {
            Alert konfirmasi = new Alert(Alert.AlertType.CONFIRMATION,
                "Yakin ingin membatalkan pesanan ini?", ButtonType.OK, ButtonType.CANCEL);
            konfirmasi.setTitle("Konfirmasi");
            konfirmasi.setHeaderText(null);
            konfirmasi.showAndWait()
                .filter(tombol -> tombol == ButtonType.OK)
                .ifPresent(tombol -> resetPesananFX());
        });

        fxStruk = new TextArea();
        fxStruk.setEditable(false);
        fxStruk.setPrefRowCount(12);

        VBox panel = new VBox(8,
                new Label("Metode Pembayaran"), fxMetode, fxUang,
                fxBtnBayar, btnBatal, new Label("Struk"), fxStruk);
        panel.setPrefWidth(300);
        panel.setPadding(new Insets(0, 0, 0, 12));
        return panel;
    }

    // ===== Data menu untuk GUI (objek dari class yang sudah ada) =====
    private ObservableList<Menu> buatDaftarMenuFX() {
        ObservableList<Menu> daftar = FXCollections.observableArrayList();
        daftar.add(new Minuman("M001", "Latte", 18000, "Espresso dengan susu", "Large", "Dingin"));
        daftar.add(new Minuman("M002", "Cappuccino", 22000, "Espresso dengan foam susu", "Normal", "Panas"));
        daftar.add(new Minuman("M003", "Americano", 15000, "Espresso dengan air panas", "Large", "Dingin"));
        daftar.add(new Minuman("M004", "Air Mineral", 10000, "Air mineral", "Normal", "Dingin"));
        daftar.add(new Minuman("M005", "Matcha Latte", 24000, "Teh matcha dengan susu creamy", "Large", "Dingin"));
        daftar.add(new Minuman("M006", "Chocolate", 20000, "Minuman coklat hangat yang lezat", "Normal", "Panas"));
        daftar.add(new Minuman("M007", "Mont Blanc", 28000, "Minuman kopi dengan perpaduan espresso dan cream chestnut yang lembut", "Normal", "Dingin"));
        daftar.add(new Makanan("F001", "Sandwich Telur", 20000, "Roti isi telur dan sayuran"));
        daftar.add(new Makanan("F002", "Nasi Goreng Ayam", 28000, "Nasi goreng dengan ayam"));
        daftar.add(new Makanan("F003", "Ayam Karage", 26000, "Ayam goreng tepung renyah"));
        daftar.add(new Makanan("F004", "Chicken Katsu", 30000, "Ayam katsu dengan nasi dan saus"));
        daftar.add(new Snack("S001", "Mix Platter", 32000, "Beragam camilan"));
        daftar.add(new Snack("S002", "Pisang Goreng Coklat", 15000, "Pisang goreng topping coklat"));
        daftar.add(new Snack("S003", "Cheese Cake", 28000, "Cheesecake lembut dan creamy"));
        daftar.add(new Snack("S004", "French Fries", 16000, "Kentang goreng renyah dengan bumbu"));
        return daftar;
    }
    
        // ===== VALIDASI FORM INPUT =====

    // Nama: minimal 2 karakter, hanya huruf dan spasi
    private static boolean namaValid(String nama) {
        return nama.matches("[A-Za-z ]{2,}");
    }

    // Email: format sederhana nama@domain.com
    private static boolean emailValid(String email) {
        return email.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.-]+$");
    }

    // Border merah pada kolom yang tidak valid
    private void tandaiErrorFX(TextField tf, boolean error) {
        tf.setStyle(error ? "-fx-border-color: red; -fx-border-width: 1.5;" : "");
    }

    // Pesan di bawah form: merah = error, hijau = berhasil
    private void tampilkanPesanFX(String teks, boolean error) {
        fxPesan.setText(teks);
        fxPesan.setStyle("-fx-text-fill: " + (error ? "red" : "green") + ";");
    }

    // Validasi data pelanggan sebelum pesanan dibuat
    private boolean validasiPelangganFX() {
        String nama = fxNama.getText().trim();
        String email = fxEmail.getText().trim();
        boolean namaOk = namaValid(nama);
        boolean emailOk = emailValid(email);

        tandaiErrorFX(fxNama, !namaOk);
        tandaiErrorFX(fxEmail, !emailOk);

        if (!namaOk) {
            tampilkanPesanFX("Nama minimal 2 huruf dan hanya boleh berisi huruf!", true);
            return false;
        }
        if (!emailOk) {
            tampilkanPesanFX("Format email tidak valid (contoh: nama@gmail.com)", true);
            return false;
        }
        return true;
    }

        // ===== Aksi: tambah item ke keranjang =====
    private void tambahItemFX() {
        tampilkanPesanFX("", false);

        // Data pelanggan hanya divalidasi saat pesanan pertama dibuat
        if (fxPesananAktif == null && !validasiPelangganFX()) {
            return;
        }

        Menu menu = fxListMenu.getSelectionModel().getSelectedItem();
        if (menu == null) {
            tampilkanPesanFX("Pilih menu terlebih dahulu!", true);
            return;
        }

        try {
            if (fxPesananAktif == null) {
                String no = String.format("%03d", fxNomorTransaksi);
                Pelanggan pelanggan = new Pelanggan("C" + no, fxNama.getText().trim(), fxEmail.getText().trim());
                fxPesananAktif = pelanggan.buatPesanan("OR" + no, LocalDate.now().toString());

                // Data pelanggan dikunci selama pesanan berjalan
                fxNama.setDisable(true);
                fxEmail.setDisable(true);
            }
            ItemPesanan item = new ItemPesanan(menu, fxJumlah.getValue(), fxCatatan.getText().trim());
            fxPesananAktif.tambahItem(item);
            fxItemKeranjang.add(item);
            fxCatatan.clear();
            perbaruiTotalFX();
            tampilkanPesanFX(item.getJumlah() + "x " + menu.getNamaMenu() + " ditambahkan", false);
        } catch (IllegalArgumentException ex) {
            tampilkanPesanFX(ex.getMessage(), true);   // exception dari ItemPesanan
        }
    }

    // ===== Aksi: hapus item =====
    private void hapusItemFX() {
        ItemPesanan dipilih = fxListKeranjang.getSelectionModel().getSelectedItem();
        if (dipilih != null && fxPesananAktif != null) {
            fxPesananAktif.hapusItem(dipilih);
            fxItemKeranjang.remove(dipilih);
            perbaruiTotalFX();
            tampilkanPesanFX("Item dihapus dari keranjang", false);
        }
    }

    // ===== Aksi: bayar =====
    private void bayarFX() {
        if (fxPesananAktif == null || fxItemKeranjang.isEmpty()) {
            peringatanFX("Keranjang masih kosong!");
            return;
        }
        try {
            String no = String.format("%03d", fxNomorTransaksi);
            double total = fxPesananAktif.hitungTotal();
            Pembayaran pembayaranFX;
            String info = "Pembayaran berhasil!";

            if ("Tunai".equals(fxMetode.getValue())) {
                String teksUang = fxUang.getText().trim();
                if (teksUang.isEmpty()) {
                    tandaiErrorFX(fxUang, true);
                    peringatanFX("Masukkan uang yang diterima!");
                    return;
                }
                double uang = Double.parseDouble(teksUang);
                if (uang < total) {
                    tandaiErrorFX(fxUang, true);
                    peringatanFX("Uang kurang " + formatRupiah(total - uang) + " dari total tagihan.");
                    return;
                }
                pembayaranFX = new PembayaranTunai("P" + no, fxPesananAktif, uang);
                info = "Pembayaran berhasil! Kembalian " + formatRupiah(uang - total);
            } else {
                pembayaranFX = new PembayaranQRIS("P" + no, fxPesananAktif, "QR" + System.currentTimeMillis());
            }

            // Polymorphism: prosesPembayaran() berbeda sesuai tipe pembayaran
            if (pembayaranFX.prosesPembayaran(pembayaranFX.getTotalBayar())) {
                fxPesananAktif.updateStatus("selesai");
                fxStruk.setText(buatStrukFX(pembayaranFX));
                fxNomorTransaksi++;
                bersihkanFormFX();
                tampilkanPesanFX(info, false);
            } else {
                peringatanFX("Pembayaran gagal diproses!");
            }
        } catch (NumberFormatException ex) {
            tandaiErrorFX(fxUang, true);
            peringatanFX("Uang diterima harus berupa angka!");
        } catch (IllegalStateException | IllegalArgumentException ex) {
            peringatanFX(ex.getMessage());
        }
    }

    // Mengembalikan form ke kondisi awal untuk pelanggan berikutnya
    private void bersihkanFormFX() {
        fxPesananAktif = null;
        fxItemKeranjang.clear();
        fxUang.clear();
        fxNama.clear();
        fxEmail.clear();
        fxNama.setDisable(false);
        fxEmail.setDisable(false);
        tandaiErrorFX(fxUang, false);
        perbaruiTotalFX();
    }

    private void resetPesananFX() {
        bersihkanFormFX();
        fxStruk.clear();
        tampilkanPesanFX("Pesanan dibatalkan", false);
    }

    private String buatStrukFX(Pembayaran pembayaranFX) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== STRUK KEDAI KOPI FERDI ===\n");
        sb.append("Pelanggan : ").append(fxPesananAktif.getPelanggan().getNama()).append("\n");
        sb.append("ID Pesanan: ").append(fxPesananAktif.getIdPesanan()).append("\n");
        sb.append("Tanggal   : ").append(fxPesananAktif.getTanggal()).append("\n");
        sb.append("------------------------------\n");
        for (ItemPesanan item : fxPesananAktif.getDaftarItemPesanan()) {
            sb.append(item).append("\n");
        }
        sb.append("------------------------------\n");
        sb.append("Total     : ").append(formatRupiah(pembayaranFX.getTotalBayar())).append("\n");
        sb.append("Metode    : ").append(pembayaranFX.getMetode()).append("\n");
        sb.append("Status    : ").append(fxPesananAktif.getStatus()).append("\n");
        return sb.toString();
    }

    private void perbaruiTotalFX() {
        double total = (fxPesananAktif == null) ? 0 : fxPesananAktif.hitungTotal();
        fxTotal.setText("Total: " + formatRupiah(total));
    }

//    private void bersihkanFormFX() {
//        fxPesananAktif = null;
//        fxItemKeranjang.clear();
//        fxUang.clear();
//        perbaruiTotalFX();
//    }
//
//    private void resetPesananFX() {
//        bersihkanFormFX();
//        fxStruk.clear();
//    }

    private void peringatanFX(String pesan) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Peringatan");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

} // class KedaiKopiFerdi