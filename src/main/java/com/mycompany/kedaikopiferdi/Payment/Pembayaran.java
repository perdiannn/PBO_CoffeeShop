/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.Payment;

/**
 *
 * @author ASUS
 */
import com.mycompany.kedaikopiferdi.Model.Pesanan;
import com.mycompany.kedaikopiferdi.Model.Menu;

/*
 * Abstract class Pembayaran
 */
public abstract class Pembayaran implements Payable {

    // Field 
    private String idPembayaran;
    private Pesanan pesanan;
    private double totalBayar;
    private String metode;

    // Constructor
    // Menambahkan Exceotion Handling untuk validasi pesanan kosong
    public Pembayaran(String idPembayaran, Pesanan pesanan, String metode) {
        if (pesanan.getDaftarItemPesanan().isEmpty()) {
            throw new IllegalStateException("Pesanan masih kosong, pembayaran tidak bisa diproses!");
        }
        
        this.idPembayaran = idPembayaran;
        this.pesanan = pesanan;
        this.totalBayar = pesanan.hitungTotal();
        this.metode = metode;
    }

    // Getter
    public String getIdPembayaran() {
        return idPembayaran;
    }

    public Pesanan getPesanan() {
        return pesanan;
    }

    public double getTotalBayar() {
        return totalBayar;
    }

    public String getMetode() {
        return metode;
    }

    // Method umum 
    @Override
    public void cetakStruk() {
        System.out.println("=== STRUK PEMBAYARAN ===");
        System.out.println("ID Pembayaran : " + idPembayaran);
        System.out.println("ID Pesanan    : " + pesanan.getIdPesanan());
        System.out.println("Metode        : " + metode);
        System.out.println("Total Bayar   : " + Menu.formatRupiah(totalBayar));
    }

    // prosesPembayaran() sengaja tidak diimplementasikan di sini,
    // karena setiap metode pembayaran punya proses yang berbeda (Polymorphism)
}
