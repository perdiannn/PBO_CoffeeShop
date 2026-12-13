/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.Model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * DATA TOKO (MODEL)
 * Menyimpan data yang dipakai bersama oleh semua halaman:
 * menu, pelanggan, keranjang, pesanan aktif, dan riwayat transaksi.
 * Memakai ObservableList sehingga tampilan ikut berubah otomatis saat data berubah.
 */
public class DataToko {

    // ===== Data utama (Collection Framework) =====
    private final ObservableList<Menu> daftarMenu = FXCollections.observableArrayList();
    private final ObservableList<Pelanggan> daftarPelanggan = FXCollections.observableArrayList();
    private final ObservableList<ItemPesanan> keranjang = FXCollections.observableArrayList();
    private final ObservableList<Transaksi> riwayat = FXCollections.observableArrayList();

    // Pesanan yang sedang berjalan
    private Pelanggan pelangganAktif;
    private Pesanan pesananAktif;

    // Penomoran otomatis
    private int nomorPesanan = 1;
    private int nomorPelanggan = 1;

    public DataToko() {
        isiMenuAwal();
        isiPelangganAwal();
        isiTransaksiContoh();   // beri tanda // pada baris ini jika tidak ingin ada data contoh
    }


    // DATA AWAL
    private void isiMenuAwal() {
        daftarMenu.add(new Minuman("M001", "Latte", 18000, "Espresso dengan susu", "Large", "Dingin"));
        daftarMenu.add(new Minuman("M002", "Cappuccino", 22000, "Espresso dengan foam susu", "Normal", "Panas"));
        daftarMenu.add(new Minuman("M003", "Americano", 15000, "Espresso dengan air panas", "Large", "Dingin"));
        daftarMenu.add(new Minuman("M004", "Air Mineral", 10000, "Air mineral", "Normal", "Dingin"));
        daftarMenu.add(new Minuman("M005", "Matcha Latte", 24000, "Teh matcha dengan susu creamy", "Large", "Dingin"));
        daftarMenu.add(new Minuman("M006", "Chocolate", 20000, "Minuman coklat hangat yang lezat", "Normal", "Panas"));
        daftarMenu.add(new Minuman("M007", "Mont Blanc", 28000, "Minuman kopi dengan perpaduan espresso dan cream chestnut yang lembut", "Normal", "Dingin"));
        daftarMenu.add(new Makanan("F001", "Sandwich Telur", 20000, "Roti isi telur dan sayuran"));
        daftarMenu.add(new Makanan("F002", "Nasi Goreng Ayam", 28000, "Nasi goreng dengan ayam"));
        daftarMenu.add(new Makanan("F003", "Ayam Karage", 26000, "Ayam goreng tepung renyah"));
        daftarMenu.add(new Makanan("F004", "Chicken Katsu", 30000, "Ayam katsu dengan nasi dan saus"));
        daftarMenu.add(new Snack("S001", "Mix Platter", 32000, "Beragam camilan"));
        daftarMenu.add(new Snack("S002", "Pisang Goreng Coklat", 15000, "Pisang goreng topping coklat"));
        daftarMenu.add(new Snack("S003", "Cheese Cake", 28000, "Cheesecake lembut dan creamy"));
        daftarMenu.add(new Snack("S004", "French Fries", 16000, "Kentang goreng renyah dengan bumbu"));
    }

    private void isiPelangganAwal() {
        tambahPelanggan("Ferdi", "ferdi7@gmail.com");
        tambahPelanggan("Zavyn", "zavyn12@gmail.com");
        tambahPelanggan("Jezmavy", "jezm17@gmail.com");
        tambahPelanggan("Florinda", "florin19@gmail.com");
        tambahPelanggan("Usman", "usman20@gmail.com");
    }

    // Tiga transaksi contoh agar Dashboard dan Laporan langsung berisi saat didemokan
    private void isiTransaksiContoh() {
        buatTransaksiContoh("P001", "Tunai", daftarPelanggan.get(0),
                new Menu[]{daftarMenu.get(0), daftarMenu.get(7), daftarMenu.get(12)},
                new int[]{2, 1, 2});
        buatTransaksiContoh("P002", "QRIS", daftarPelanggan.get(1),
                new Menu[]{daftarMenu.get(1), daftarMenu.get(13)},
                new int[]{2, 1});
        buatTransaksiContoh("P003", "Tunai", daftarPelanggan.get(2),
                new Menu[]{daftarMenu.get(4), daftarMenu.get(8), daftarMenu.get(14)},
                new int[]{1, 1, 2});
    }

    private void buatTransaksiContoh(String idBayar, String metode, Pelanggan pelanggan,
            Menu[] menu, int[] jumlah) {
        Pesanan pesanan = pelanggan.buatPesanan(
                String.format("OR%03d", nomorPesanan++), LocalDate.now().toString());
        for (int i = 0; i < menu.length; i++) {
            pesanan.tambahItem(new ItemPesanan(menu[i], jumlah[i], ""));
        }
        pesanan.setStatus("selesai");
        riwayat.add(new Transaksi(idBayar, pesanan, metode, pesanan.hitungTotal()));
    }


    // GETTER & SETTER
    public ObservableList<Menu> getDaftarMenu() {
        return daftarMenu;
    }

    public ObservableList<Pelanggan> getDaftarPelanggan() {
        return daftarPelanggan;
    }

    public ObservableList<ItemPesanan> getKeranjang() {
        return keranjang;
    }

    public ObservableList<Transaksi> getRiwayat() {
        return riwayat;
    }

    public Pelanggan getPelangganAktif() {
        return pelangganAktif;
    }

    public void setPelangganAktif(Pelanggan pelanggan) {
        this.pelangganAktif = pelanggan;
    }

    public Pesanan getPesananAktif() {
        return pesananAktif;
    }

    public boolean adaPesananAktif() {
        return pesananAktif != null;
    }


    // DATA PELANGGAN & MENU (MASTER)
    public Pelanggan tambahPelanggan(String nama, String email) {
        Pelanggan pelanggan = new Pelanggan(String.format("C%03d", nomorPelanggan++), nama, email);
        daftarPelanggan.add(pelanggan);
        return pelanggan;
    }

    // ID menu otomatis: M = Minuman, F = Makanan, S = Snack
    public String buatIdMenu(String jenis) {
        String awalan = "Minuman".equals(jenis) ? "M" : ("Makanan".equals(jenis) ? "F" : "S");
        int nomor = 1;
        while (idMenuAda(String.format("%s%03d", awalan, nomor))) {
            nomor++;
        }
        return String.format("%s%03d", awalan, nomor);
    }

    private boolean idMenuAda(String id) {
        for (Menu menu : daftarMenu) {
            if (menu.getIdMenu().equals(id)) {
                return true;
            }
        }
        return false;
    }


    // PESANAN & KERANJANG

    // Menambah item ke keranjang. Pesanan dibuat otomatis pada item pertama.
    public ItemPesanan tambahItem(Menu menu, int jumlah, String catatan) {
        if (pelangganAktif == null) {
            throw new IllegalStateException("Pilih pelanggan terlebih dahulu!");
        }
        if (menu == null) {
            throw new IllegalArgumentException("Pilih menu terlebih dahulu!");
        }

        // Dibuat lebih dulu: jika jumlah tidak valid, exception dilempar sebelum pesanan dibuat
        ItemPesanan item = new ItemPesanan(menu, jumlah, catatan);

        if (pesananAktif == null) {
            pesananAktif = pelangganAktif.buatPesanan(
                    String.format("OR%03d", nomorPesanan++), LocalDate.now().toString());
        }
        pesananAktif.tambahItem(item);
        keranjang.add(item);
        return item;
    }

    public void hapusItem(ItemPesanan item) {
        if (pesananAktif == null || item == null) {
            return;
        }
        pesananAktif.hapusItem(item);
        if (keranjang.size() <= 1) {
            pesananAktif = null;   // keranjang menjadi kosong, pesanan dianggap batal
        }
        keranjang.remove(item);
    }

    public void batalkanPesanan() {
        pesananAktif = null;
        keranjang.clear();
    }

    public double getTotal() {
        return (pesananAktif == null) ? 0 : pesananAktif.hitungTotal();
    }

    public int jumlahPorsiKeranjang() {
        int jumlah = 0;
        for (ItemPesanan item : keranjang) {
            jumlah += item.getJumlah();
        }
        return jumlah;
    }

    // Mencatat pesanan aktif sebagai transaksi selesai, lalu mengosongkan keranjang
    public Transaksi catatTransaksi(String idPembayaran, String metode) {
        if (pesananAktif == null || keranjang.isEmpty()) {
            throw new IllegalStateException("Tidak ada pesanan aktif untuk dibayar!");
        }
        pesananAktif.setStatus("selesai");
        Transaksi transaksi = new Transaksi(idPembayaran, pesananAktif, metode, pesananAktif.hitungTotal());
        riwayat.add(transaksi);
        batalkanPesanan();
        return transaksi;
    }


    // STATISTIK UNTUK LAPORAN
    public double totalPendapatan() {
        double total = 0;
        for (Transaksi transaksi : riwayat) {
            total += transaksi.getTotal();
        }
        return total;
    }

    public int totalPorsiTerjual() {
        int total = 0;
        for (Transaksi transaksi : riwayat) {
            total += transaksi.getJumlahPorsi();
        }
        return total;
    }

    // HashMap: nama menu -> jumlah porsi terjual, diurutkan dari yang terbanyak
    public Map<String, Integer> porsiTerjualPerMenu() {
        Map<String, Integer> hitung = new HashMap<>();
        for (Transaksi transaksi : riwayat) {
            for (ItemPesanan item : transaksi.getPesanan().getDaftarItemPesanan()) {
                hitung.merge(item.getMenu().getNamaMenu(), item.getJumlah(), Integer::sum);
            }
        }

        List<Map.Entry<String, Integer>> daftar = new ArrayList<>(hitung.entrySet());
        daftar.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        Map<String, Integer> terurut = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entri : daftar) {
            terurut.put(entri.getKey(), entri.getValue());
        }
        return terurut;
    }

    // Pendapatan dikelompokkan per kategori menu (Minuman / Makanan / Snack)
    public Map<String, Double> pendapatanPerKategori() {
        Map<String, Double> hasil = new LinkedHashMap<>();
        for (Transaksi transaksi : riwayat) {
            for (ItemPesanan item : transaksi.getPesanan().getDaftarItemPesanan()) {
                hasil.merge(item.getMenu().getKategori(), item.subtotal(), Double::sum);
            }
        }
        return hasil;
    }

    // Pendapatan dikelompokkan per metode pembayaran (Tunai / QRIS)
    public Map<String, Double> pendapatanPerMetode() {
        Map<String, Double> hasil = new LinkedHashMap<>();
        for (Transaksi transaksi : riwayat) {
            hasil.merge(transaksi.getMetode(), transaksi.getTotal(), Double::sum);
        }
        return hasil;
    }
}
