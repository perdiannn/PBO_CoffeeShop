/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.Controller;

import com.mycompany.kedaikopiferdi.Model.DataToko;
import com.mycompany.kedaikopiferdi.Model.ItemPesanan;
import com.mycompany.kedaikopiferdi.Model.Menu;
import com.mycompany.kedaikopiferdi.Model.Pelanggan;
import com.mycompany.kedaikopiferdi.Model.Pesanan;
import com.mycompany.kedaikopiferdi.View.HalamanView;
import com.mycompany.kedaikopiferdi.View.KedaiKopiView;
import com.mycompany.kedaikopiferdi.View.KeranjangView;
import com.mycompany.kedaikopiferdi.View.PemesananView;
import com.mycompany.kedaikopiferdi.View.RingkasanView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javafx.beans.binding.Bindings;
import javafx.collections.ListChangeListener;

/**
 * CONTROLLER HALAMAN: PILIH MENU, RINGKASAN PESANAN, KERANJANG
 * Mengurus alur membuat pesanan sampai siap dibayar.
 */
public class PemesananController {

    private final DataToko data;
    private final KedaiKopiView shell;
    private final PemesananView pemesananView;
    private final RingkasanView ringkasanView;
    private final KeranjangView keranjangView;

    public PemesananController(DataToko data, KedaiKopiView shell, PemesananView pemesananView,
            RingkasanView ringkasanView, KeranjangView keranjangView) {
        this.data = data;
        this.shell = shell;
        this.pemesananView = pemesananView;
        this.ringkasanView = ringkasanView;
        this.keranjangView = keranjangView;

        pemesananView.setDaftarMenu(data.getDaftarMenu());
        pemesananView.setDaftarPelanggan(data.getDaftarPelanggan());
        keranjangView.setItems(data.getKeranjang());

        aturEvent();
        perbaruiSemua();
    }

    private void aturEvent() {
        // Halaman Pilih Menu 
        // Pelanggan terkunci selama keranjang berisi item
        pemesananView.getCbPelanggan().disableProperty().bind(Bindings.isNotEmpty(data.getKeranjang()));

        pemesananView.getListMenu().getSelectionModel().selectedItemProperty().addListener(
                (obs, lama, baru) -> pemesananView.setMenuDipilih(baru == null
                        ? "Belum ada menu dipilih"
                        : baru.getNamaMenu() + "  -  " + Menu.formatRupiah(baru.hitungHarga())));

        pemesananView.getBtnTambah().setOnAction(event -> tambahItem());
        pemesananView.getListMenu().setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                tambahItem();
            }
        });
        pemesananView.getBtnLihatKeranjang().setOnAction(
                event -> shell.tampilkanHalaman(HalamanView.KERANJANG));

        // Halaman Ringkasan 
        ringkasanView.setSaatDitampilkan(this::perbaruiRingkasan);
        ringkasanView.getBtnKeranjang().setOnAction(
                event -> shell.tampilkanHalaman(HalamanView.KERANJANG));
        ringkasanView.getBtnBayar().setOnAction(
                event -> shell.tampilkanHalaman(HalamanView.PEMBAYARAN));

        // Halaman Keranjang 
        keranjangView.getBtnHapus().setOnAction(event -> hapusItem());
        keranjangView.getTabel().getSelectionModel().selectedItemProperty().addListener(
                (obs, lama, baru) -> keranjangView.getBtnHapus().setDisable(baru == null));
        keranjangView.getBtnKosongkan().setOnAction(event -> kosongkan());
        keranjangView.getBtnLanjut().setOnAction(
                event -> shell.tampilkanHalaman(HalamanView.PEMBAYARAN));

        // Setiap keranjang berubah, semua tampilan terkait ikut diperbarui
        data.getKeranjang().addListener((ListChangeListener<ItemPesanan>) perubahan -> perbaruiSemua());
    }

    // Tambah item 
    private void tambahItem() {
        Pelanggan pelanggan = pemesananView.getCbPelanggan().getValue();
        if (pelanggan == null || !data.getDaftarPelanggan().contains(pelanggan)) {
            shell.setStatusError("Pilih pelanggan terlebih dahulu!");
            return;
        }
        data.setPelangganAktif(pelanggan);

        Menu menu = pemesananView.getListMenu().getSelectionModel().getSelectedItem();
        Integer jumlah = pemesananView.getJumlahSpinner().getValue();
        if (jumlah == null) {
            shell.setStatusError("Jumlah harus berupa angka!");
            return;
        }

        try {
            ItemPesanan item = data.tambahItem(menu, jumlah,
                    pemesananView.getCatatanField().getText().trim());
            pemesananView.getCatatanField().clear();
            shell.setStatusSukses(item.getJumlah() + "x " + item.getMenu().getNamaMenu()
                    + " ditambahkan ke keranjang.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            shell.setStatusError(ex.getMessage());   // pesan dari validasi di class Model
        }
    }

    // Hapus item 
    private void hapusItem() {
        ItemPesanan dipilih = keranjangView.getTabel().getSelectionModel().getSelectedItem();
        if (dipilih == null) {
            shell.setStatusError("Pilih item pada tabel terlebih dahulu.");
            return;
        }
        data.hapusItem(dipilih);
        shell.setStatusInfo("Item dihapus dari keranjang.");
    }

    // Kosongkan keranjang 
    private void kosongkan() {
        if (data.getKeranjang().isEmpty()) {
            shell.setStatusInfo("Keranjang sudah kosong.");
            return;
        }
        if (shell.konfirmasi("Kosongkan Keranjang", "Hapus semua item dan batalkan pesanan ini?")) {
            data.batalkanPesanan();
            shell.setStatusInfo("Keranjang dikosongkan.");
        }
    }


    // MEMPERBARUI TAMPILAN
    private void perbaruiSemua() {
        int jenis = data.getKeranjang().size();
        int porsi = data.jumlahPorsiKeranjang();

        pemesananView.setInfoKeranjang(jenis == 0
                ? "Keranjang masih kosong"
                : "Keranjang: " + jenis + " jenis item, " + porsi + " porsi");

        keranjangView.setInfoJumlah(jenis + " jenis item  |  " + porsi + " porsi");
        keranjangView.setTotal(Menu.formatRupiah(data.getTotal()));

        perbaruiRingkasan();
    }

    private void perbaruiRingkasan() {
        Pesanan pesanan = data.getPesananAktif();

        if (pesanan == null) {
            ringkasanView.tampilkanInfo("-", "-", "-", "-", "0", "0", "-");
            ringkasanView.setRincianKategori(List.of("Belum ada pesanan aktif."));
            ringkasanView.setTotal("Rp0");
            return;
        }

        ringkasanView.tampilkanInfo(
                pesanan.getPelanggan().getNama(),
                pesanan.getPelanggan().getEmail(),
                pesanan.getIdPesanan(),
                pesanan.getTanggal(),
                String.valueOf(data.getKeranjang().size()),
                String.valueOf(data.jumlahPorsiKeranjang()),
                pesanan.getStatus());

        // Rincian dikelompokkan per kategori menu (Minuman / Makanan / Snack)
        Map<String, Integer> porsi = new LinkedHashMap<>();
        Map<String, Double> nilai = new LinkedHashMap<>();
        for (ItemPesanan item : data.getKeranjang()) {
            String kategori = item.getMenu().getKategori();
            porsi.merge(kategori, item.getJumlah(), Integer::sum);
            nilai.merge(kategori, item.subtotal(), Double::sum);
        }

        List<String> baris = new ArrayList<>();
        for (Map.Entry<String, Double> entri : nilai.entrySet()) {
            baris.add(entri.getKey() + " : " + porsi.get(entri.getKey()) + " porsi  -  "
                    + Menu.formatRupiah(entri.getValue()));
        }
        if (baris.isEmpty()) {
            baris.add("Keranjang masih kosong.");
        }
        ringkasanView.setRincianKategori(baris);
        ringkasanView.setTotal(Menu.formatRupiah(data.getTotal()));
    }
}
