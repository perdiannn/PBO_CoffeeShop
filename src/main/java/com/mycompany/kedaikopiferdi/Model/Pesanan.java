/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.Model;

// Menambahkan ArrayList pada class pesanan
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;
/**
 *
 * @author ASUS
 */
/*
 * Class Pesanan (Order)
 */
public class Pesanan implements Serializable {
    private static final long serialVersionUID = 1L;

    // Field 
    private String idPesanan;
    private String tanggal;
    private Pelanggan pelanggan;
    // Field Array List
    private List<ItemPesanan> daftarItemPesanan;
    private String status; // diproses / selesai / diambil

    // Constructor 
    public Pesanan(String idPesanan, String tanggal, Pelanggan pelanggan) {
        this.idPesanan = idPesanan;
        this.tanggal = tanggal;
        this.pelanggan = pelanggan;
        this.daftarItemPesanan = new ArrayList<>();
        this.status = "diproses";
    }

    // Getter & Setter 
    public String getIdPesanan() {
        return idPesanan;
    }

    public String getTanggal() {
        return tanggal;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public List<ItemPesanan> getDaftarItemPesanan() {
        return daftarItemPesanan;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Method Overloading: Menerima Object ItemPesanan
    // Relasi antar objek dari Pesanan ke ItemPesanan (Composition)
    // karena Pesanan punya List<ItemPesanan> dan 
    // membuat ItemPesanan sendiri lewat tambahItem(menu, jumlah). Item tidak berdiri sendiri tanpa pesanan
    public void tambahItem(ItemPesanan item) {
        daftarItemPesanan.add(item);
    }
    
    // Method Overloading versi 2: Menerima Menu, Jumlah
    public void tambahItem(Menu menu, int jumlah) {
        daftarItemPesanan.add(new ItemPesanan(menu, jumlah, ""));
    }
    
    // Method Overloading: Menerima Menu, Jumlah, catatan
    public void tambahItem(Menu menu, int jumlah, String catatan) {
        daftarItemPesanan.add(new ItemPesanan(menu, jumlah, catatan));
    }

    public void hapusItem(ItemPesanan item) {
        daftarItemPesanan.remove(item);
    }

    /**
     * Menghitung total harga seluruh item dalam pesanan.
     */
    // Pesanan menyimpan data pelanggan terjadi relasi antar objek (Association)
    public double hitungTotal() {
        double total = 0;
        for (ItemPesanan item : daftarItemPesanan) {
            total += item.subtotal();
        }
        return total;
    }

    public void updateStatus(String statusBaru) {
        this.status = statusBaru;
        System.out.println("Status pesanan " + idPesanan + " diubah menjadi: " + statusBaru);
    }

    public void cetakDetail() {
        System.out.println("=== Detail Pesanan " + idPesanan + " ===");
        System.out.println("Pelanggan : " + pelanggan.getNama());
        System.out.println("Tanggal   : " + tanggal);
        for (ItemPesanan item : daftarItemPesanan) {
            System.out.println("- " + item);
        }
        System.out.println("Total     : " + Menu.formatRupiah(hitungTotal()));
        System.out.println("Status    : " + status);
    }
}
