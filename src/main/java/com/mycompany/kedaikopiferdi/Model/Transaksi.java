/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.Model;

import java.io.Serializable;

/**
 * Transaksi = satu pembayaran yang sudah selesai.
 * Menyimpan pesanan yang dibayar beserta metode dan totalnya.
 * Dipakai oleh halaman Riwayat Transaksi, Dashboard, dan Laporan Penjualan.
 */
public class Transaksi implements Serializable {

    private static final long serialVersionUID = 1L;

    // Field private (Encapsulation): hanya bisa dibaca lewat getter
    private final String idPembayaran;
    private final Pesanan pesanan;
    private final String metode;
    private final double total;

    public Transaksi(String idPembayaran, Pesanan pesanan, String metode, double total) {
        this.idPembayaran = idPembayaran;
        this.pesanan = pesanan;
        this.metode = metode;
        this.total = total;
    }

    public String getIdPembayaran() {
        return idPembayaran;
    }

    public Pesanan getPesanan() {
        return pesanan;
    }

    public String getMetode() {
        return metode;
    }

    public double getTotal() {
        return total;
    }

    // Kemudahan akses data pesanan
    public String getIdPesanan() {
        return pesanan.getIdPesanan();
    }

    public String getNamaPelanggan() {
        return pesanan.getPelanggan().getNama();
    }

    public String getTanggal() {
        return pesanan.getTanggal();
    }

    // Total porsi (jumlah semua item) pada transaksi ini
    public int getJumlahPorsi() {
        int jumlah = 0;
        for (ItemPesanan item : pesanan.getDaftarItemPesanan()) {
            jumlah += item.getJumlah();
        }
        return jumlah;
    }
}

