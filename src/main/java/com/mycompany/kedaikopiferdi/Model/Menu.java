/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.Model;

import java.util.Locale;
import java.io.Serializable;

/**
 *
 * @author ASUS
 */
public abstract class Menu implements Serializable {
    private static final long serialVersionUID = 1L;

    // Field 
    private String idMenu;
    private String namaMenu;
    private double harga;
    private String kategori;
    private String deskripsi;

    // Constructor 
    public Menu(String idMenu, String namaMenu, double harga, String kategori, String deskripsi) {
        this.idMenu = idMenu;
        this.namaMenu = namaMenu;
        this.harga = harga;
        this.kategori = kategori;
        this.deskripsi = deskripsi;
    }

    // Getter & Setter 
    public String getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(String idMenu) {
        this.idMenu = idMenu;
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public void setNamaMenu(String namaMenu) {
        this.namaMenu = namaMenu;
    }

    public double getHarga() {
        return this.harga; // protected hanya dipanggil oleh subclass
    }

    public void setHarga(double harga) {
        if (harga <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari 0!");
            // System.out.println("Harga tidak boleh bernilai negatif! Harga diset ke 0.");
        }
        this.harga = harga;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    // Method
    public String getInfo() {
        return "[" + kategori + "] " + namaMenu + " - Rp" + harga;
    }

    // Method Abstract, akan di-override oleh subclass
    public abstract double hitungHarga();
    
    // Method Abstract: tiap subclass tentukan kategori display
    public abstract String getKategoriTampilan();
    
    // Overloading, nama method sama, tetapi memiliki parameter berbeda
    public double hitungHarga(int jumlah) {
        return hitungHarga() * jumlah;
    }
    
        // Method bantu format rupiah, dipakai oleh class lain lewat Menu.formatRupiah(...)
    public static String formatRupiah(double angka) {
        return String.format(Locale.forLanguageTag("id-ID"), "Rp%,.0f", angka);
    }
}
