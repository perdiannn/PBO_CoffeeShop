/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.Model;

/**
 *
 * @author ASUS
 */
/*
 * Class Snack merupakan turunan (inheritance) dari class Menu.
 */
public class Snack extends Menu {

    public Snack(String idMenu, String namaMenu, double harga, String deskripsi) {
        super(idMenu, namaMenu, harga, "Snack", deskripsi);
    }

    /**
     * Override method hitungHarga() dari class Menu.
     * Harga snack tetap, tidak ada tambahan ukuran.
     */
    @Override
    public double hitungHarga() {
        return getHarga();
    }
    
    /**
     * Override method getInfo() dari class Menu.
     * Menambahkan keterangan bahwa menu merupakan camilan.
     * @return informasi snack
     */
    @Override
    public String getInfo() {
        return super.getInfo() + " (Camilan)";
    }
    
    @Override
    public String getKategoriTampilan() {
        return "Snack";
    }
}
