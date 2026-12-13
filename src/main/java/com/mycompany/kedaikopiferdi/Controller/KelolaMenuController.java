/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.Controller;

import com.mycompany.kedaikopiferdi.Model.DataToko;
import com.mycompany.kedaikopiferdi.Model.ItemPesanan;
import com.mycompany.kedaikopiferdi.Model.Makanan;
import com.mycompany.kedaikopiferdi.Model.Menu;
import com.mycompany.kedaikopiferdi.Model.Minuman;
import com.mycompany.kedaikopiferdi.Model.Snack;
import com.mycompany.kedaikopiferdi.View.KedaiKopiView;
import com.mycompany.kedaikopiferdi.View.KelolaMenuView;

/**
 * CONTROLLER HALAMAN: KELOLA MENU
 * Menambah, mengubah, dan menghapus menu.
 * Jenis menu menentukan class yang dibuat (Minuman / Makanan / Snack).
 */
public class KelolaMenuController {

    private final DataToko data;
    private final KedaiKopiView shell;
    private final KelolaMenuView view;

    private Menu dipilih;   // menu yang sedang diubah (null = mode tambah)

    public KelolaMenuController(DataToko data, KedaiKopiView shell, KelolaMenuView view) {
        this.data = data;
        this.shell = shell;
        this.view = view;

        view.setDaftar(data.getDaftarMenu());
        aturEvent();
        view.setPilihanMinuman(true);
        tampilkanIdBerikutnya();
    }

    private void aturEvent() {
        // Ukuran & suhu hanya aktif untuk Minuman
        view.getCbJenis().valueProperty().addListener((obs, lama, baru) -> {
            view.setPilihanMinuman("Minuman".equals(baru));
            if (dipilih == null) {
                tampilkanIdBerikutnya();
            }
        });

        // Kolom harga hanya menerima angka
        view.getHargaField().textProperty().addListener((obs, lama, baru) -> {
            if (!baru.matches("\\d*")) {
                view.getHargaField().setText(lama);
            } else {
                view.tandaiError(view.getHargaField(), false);
            }
        });
        view.getNamaField().textProperty().addListener((obs, lama, baru) ->
                view.tandaiError(view.getNamaField(), false));

        view.getTabel().getSelectionModel().selectedItemProperty().addListener(
                (obs, lama, baru) -> pilihMenu(baru));

        view.getBtnSimpan().setOnAction(event -> simpan());
        view.getBtnReset().setOnAction(event -> reset());
        view.getBtnHapus().setOnAction(event -> hapus());
    }

    private void tampilkanIdBerikutnya() {
        view.getIdField().setText(data.buatIdMenu(view.getCbJenis().getValue()));
    }

    // Simpan (tambah baru atau perbarui) 
    private void simpan() {
        String nama = view.getNamaField().getText().trim();
        String teksHarga = view.getHargaField().getText().trim();
        String deskripsi = view.getDeskripsiField().getText().trim();

        if (nama.isEmpty()) {
            view.tandaiError(view.getNamaField(), true);
            shell.setStatusError("Nama menu wajib diisi!");
            return;
        }
        if (teksHarga.isEmpty()) {
            view.tandaiError(view.getHargaField(), true);
            shell.setStatusError("Harga menu wajib diisi!");
            return;
        }

        try {
            double harga = Double.parseDouble(teksHarga);

            if (dipilih == null) {
                tambahMenuBaru(nama, harga, deskripsi);
            } else {
                perbaruiMenu(nama, harga, deskripsi);
            }
            reset();
        } catch (IllegalArgumentException ex) {
            // Pesan dari validasi setter di class Menu (harga harus lebih dari 0)
            view.tandaiError(view.getHargaField(), true);
            shell.setStatusError(ex.getMessage());
        }
    }

    private void tambahMenuBaru(String nama, double harga, String deskripsi) {
        String jenis = view.getCbJenis().getValue();
        String id = data.buatIdMenu(jenis);

        // Inheritance + Polymorphism: tipe object ditentukan oleh jenis yang dipilih
        Menu baru;
        if ("Minuman".equals(jenis)) {
            baru = new Minuman(id, nama, harga, deskripsi,
                    view.getCbUkuran().getValue(), view.getCbSuhu().getValue());
        } else if ("Makanan".equals(jenis)) {
            baru = new Makanan(id, nama, harga, deskripsi);
        } else {
            baru = new Snack(id, nama, harga, deskripsi);
        }

        baru.setHarga(harga);   // validasi di setter (Encapsulation): harus lebih dari 0
        data.getDaftarMenu().add(baru);
        shell.setStatusSukses("Menu " + nama + " (" + id + ") berhasil ditambahkan.");
    }

    private void perbaruiMenu(String nama, double harga, String deskripsi) {
        dipilih.setHarga(harga);   // dicek lebih dulu: jika tidak valid, tidak ada data yang berubah
        dipilih.setNamaMenu(nama);
        dipilih.setDeskripsi(deskripsi);

        if (dipilih instanceof Minuman) {
            Minuman minuman = (Minuman) dipilih;
            minuman.setUkuran(view.getCbUkuran().getValue());
            minuman.setSuhu(view.getCbSuhu().getValue());
        }
        view.getTabel().refresh();
        shell.setStatusSukses("Menu " + nama + " berhasil diperbarui.");
    }

    // Reset Form 
    private void reset() {
        dipilih = null;
        view.getTabel().getSelectionModel().clearSelection();
        view.kosongkanForm();
        view.setModeUbah(false);
        view.setPilihanMinuman(true);
        tampilkanIdBerikutnya();
    }

    // Hapus 
    private void hapus() {
        if (dipilih == null) {
            shell.setStatusError("Pilih menu pada tabel terlebih dahulu.");
            return;
        }
        for (ItemPesanan item : data.getKeranjang()) {
            if (item.getMenu() == dipilih) {
                shell.setStatusError("Menu ini sedang ada di keranjang. Hapus dari keranjang dulu.");
                return;
            }
        }
        if (shell.konfirmasi("Hapus Menu", "Hapus menu " + dipilih.getNamaMenu() + "?")) {
            Menu dihapus = dipilih;
            reset();
            data.getDaftarMenu().remove(dihapus);
            shell.setStatusSukses("Menu " + dihapus.getNamaMenu() + " dihapus.");
        }
    }

    // Isi form dari baris tabel yang dipilih 
    private void pilihMenu(Menu menu) {
        dipilih = menu;
        if (menu == null) {
            view.setModeUbah(false);
            return;
        }

        view.setModeUbah(true);
        view.getIdField().setText(menu.getIdMenu());
        view.getCbJenis().setValue(menu.getKategori());
        view.getNamaField().setText(menu.getNamaMenu());
        view.getHargaField().setText(String.valueOf((long) menu.getHarga()));
        view.getDeskripsiField().setText(menu.getDeskripsi());

        if (menu instanceof Minuman) {
            Minuman minuman = (Minuman) menu;
            view.setPilihanMinuman(true);
            view.getCbUkuran().setValue(minuman.getUkuran());
            view.getCbSuhu().setValue(minuman.getSuhu());
        } else {
            view.setPilihanMinuman(false);
        }
    }
}