/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.Controller;

import com.mycompany.kedaikopiferdi.Model.DataToko;
import com.mycompany.kedaikopiferdi.Model.Pelanggan;
import com.mycompany.kedaikopiferdi.View.KedaiKopiView;
import com.mycompany.kedaikopiferdi.View.PelangganView;

/**
 * CONTROLLER HALAMAN: DATA PELANGGAN
 * Menangani Simpan Data, Reset Form, dan Hapus Data pelanggan.
 */
public class PelangganController {

    private final DataToko data;
    private final KedaiKopiView shell;
    private final PelangganView view;

    private Pelanggan dipilih;   // pelanggan yang sedang diubah (null = mode tambah)

    public PelangganController(DataToko data, KedaiKopiView shell, PelangganView view) {
        this.data = data;
        this.shell = shell;
        this.view = view;

        view.setDaftar(data.getDaftarPelanggan());
        aturEvent();
    }

    // Aturan validasi (dipakai juga oleh controller lain bila perlu)
    // Nama: minimal 2 karakter, hanya huruf dan spasi
    public static boolean namaValid(String nama) {
        return nama.matches("[A-Za-z ]{2,}");
    }

    // Email: format sederhana nama@domain.com
    public static boolean emailValid(String email) {
        return email.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.-]+$");
    }

    private void aturEvent() {
        // Validasi real-time: border merah saat isi tidak valid
        view.getNamaField().textProperty().addListener((obs, lama, baru) ->
                view.tandaiError(view.getNamaField(), !baru.trim().isEmpty() && !namaValid(baru.trim())));
        view.getEmailField().textProperty().addListener((obs, lama, baru) ->
                view.tandaiError(view.getEmailField(), !baru.trim().isEmpty() && !emailValid(baru.trim())));

        // Klik baris tabel -> data masuk ke form
        view.getTabel().getSelectionModel().selectedItemProperty().addListener(
                (obs, lama, baru) -> pilihPelanggan(baru));

        view.getBtnSimpan().setOnAction(event -> simpan());
        view.getBtnReset().setOnAction(event -> reset());
        view.getBtnHapus().setOnAction(event -> hapus());
    }

    // Simpan (tambah baru atau perbarui) 
    private void simpan() {
        String nama = view.getNamaField().getText().trim();
        String email = view.getEmailField().getText().trim();

        boolean namaOk = namaValid(nama);
        boolean emailOk = emailValid(email);
        view.tandaiError(view.getNamaField(), !namaOk);
        view.tandaiError(view.getEmailField(), !emailOk);

        if (!namaOk) {
            shell.setStatusError("Masukkan Nama dan Email terlebih dahulu!");
            return;
        }
        if (!emailOk) {
            shell.setStatusError("Format email tidak valid (contoh: nama@gmail.com)");
            return;
        }

        if (dipilih == null) {
            Pelanggan baru = data.tambahPelanggan(nama, email);
            shell.setStatusSukses("Pelanggan " + baru.getNama() + " (" + baru.getIdPelanggan()
                    + ") berhasil disimpan.");
        } else {
            // Encapsulation: data diubah lewat setter, bukan langsung ke field
            dipilih.setNama(nama);
            dipilih.setEmail(email);
            view.getTabel().refresh();
            shell.setStatusSukses("Data pelanggan " + dipilih.getIdPelanggan() + " berhasil diperbarui.");
        }
        reset();
    }

    // Reset Form 
    private void reset() {
        dipilih = null;
        view.getTabel().getSelectionModel().clearSelection();
        view.kosongkanForm();
        view.setModeUbah(false);
    }

    // Hapus
    private void hapus() {
        if (dipilih == null) {
            shell.setStatusError("Pilih pelanggan pada tabel terlebih dahulu.");
            return;
        }
        if (dipilih == data.getPelangganAktif() && data.adaPesananAktif()) {
            shell.setStatusError("Pelanggan ini masih memiliki pesanan aktif. Selesaikan atau batalkan dulu.");
            return;
        }
        if (shell.konfirmasi("Hapus Data", "Hapus pelanggan " + dipilih.getNama() + "?")) {
            Pelanggan dihapus = dipilih;
            reset();
            if (data.getPelangganAktif() == dihapus) {
                data.setPelangganAktif(null);
            }
            data.getDaftarPelanggan().remove(dihapus);
            shell.setStatusSukses("Pelanggan " + dihapus.getNama() + " dihapus.");
        }
    }

    // Isi form dari baris tabel yang dipilih
    private void pilihPelanggan(Pelanggan pelanggan) {
        dipilih = pelanggan;
        if (pelanggan == null) {
            view.setModeUbah(false);
            return;
        }
        view.getNamaField().setText(pelanggan.getNama());
        view.getEmailField().setText(pelanggan.getEmail());
        view.setModeUbah(true);
    }
}
