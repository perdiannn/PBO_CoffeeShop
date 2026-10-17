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

/**
 * Class PembayaranQRIS
 * Konsep OOP: Inheritance & Polymorphism
 */
public class PembayaranQRIS extends Pembayaran {

    private String kodeReferensi;

    public PembayaranQRIS(String idPembayaran, Pesanan pesanan, String kodeReferensi) {
        super(idPembayaran, pesanan, "QRIS");
        this.kodeReferensi = kodeReferensi;
    }

    /**
     * Override sesuai kebutuhan metode QRIS: simulasi verifikasi kode referensi.
     */
    @Override
    public boolean prosesPembayaran(double jumlahBayar) {
        System.out.println("Memverifikasi pembayaran QRIS dengan referensi: " + kodeReferensi);
        System.out.println("Pembayaran QRIS berhasil sebesar " + Menu.formatRupiah(jumlahBayar));
        return true;
    }
}
