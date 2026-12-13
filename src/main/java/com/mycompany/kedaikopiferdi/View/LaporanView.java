/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kedaikopiferdi.View;

import java.util.List;
import java.util.Map;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * HALAMAN 10 - LAPORAN PENJUALAN
 * Ringkasan penjualan, rincian per metode dan kategori, grafik menu terlaris,
 * serta tombol untuk menyimpan laporan ke file.
 */
public class LaporanView extends HalamanView {

    private final Label pendapatanInfo = new Label("Rp0");
    private final Label transaksiInfo = new Label("0");
    private final Label porsiInfo = new Label("0");
    private final Label rataInfo = new Label("Rp0");
    private final ListView<String> listRincian = new ListView<>();

    private final CategoryAxis sumbuX = new CategoryAxis();
    private final NumberAxis sumbuY = new NumberAxis();
    private final BarChart<String, Number> grafik = new BarChart<>(sumbuX, sumbuY);

    private final Button btnSimpan = new Button("Simpan Laporan ke File (.txt)");

    public LaporanView() {
        super("Laporan Penjualan", "Analisis penjualan: pendapatan, kategori, metode pembayaran, dan menu terlaris.");

        // Ringkasan Penjualan
        VBox kartuRingkasan = buatKartu("RINGKASAN PENJUALAN");

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        ColumnConstraints kolomLabel = new ColumnConstraints(150);
        ColumnConstraints kolomIsi = new ColumnConstraints();
        kolomIsi.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(kolomLabel, kolomIsi);
        tambahBarisInfo(grid, 0, "Total Pendapatan", pendapatanInfo);
        tambahBarisInfo(grid, 1, "Jumlah Transaksi", transaksiInfo);
        tambahBarisInfo(grid, 2, "Total Porsi Terjual", porsiInfo);
        tambahBarisInfo(grid, 3, "Rata-rata Transaksi", rataInfo);

        Label judulRincian = new Label("Rincian Pendapatan");
        judulRincian.setStyle("-fx-text-fill: " + COKLAT_TUA + "; -fx-font-weight: bold;");

        gayaList(listRincian, teks -> teks);
        listRincian.setMinHeight(120);
        VBox.setVgrow(listRincian, Priority.ALWAYS);

        kartuRingkasan.getChildren().addAll(grid, judulRincian, listRincian);
        kartuRingkasan.setPrefWidth(340);
        kartuRingkasan.setMinWidth(300);
        kartuRingkasan.setMaxWidth(380);

        // Grafik 
        VBox kartuGrafik = buatKartu("MENU TERLARIS (PORSI TERJUAL)");

        sumbuY.setLabel("Porsi");
        sumbuY.setAutoRanging(false);
        sumbuY.setLowerBound(0);
        sumbuY.setUpperBound(5);
        sumbuY.setTickUnit(1);
        sumbuY.setMinorTickVisible(false);
        sumbuY.setTickLabelsVisible(true);
        
        grafik.setLegendVisible(false);
        grafik.setAnimated(false);
        grafik.setCategoryGap(24);
        grafik.setMinHeight(240);
        grafik.setStyle("CHART_COLOR_1: " + KARAMEL + ";");
        VBox.setVgrow(grafik, Priority.ALWAYS);

        gayaTombol(btnSimpan, COKLAT, "#563B2A");

        kartuGrafik.getChildren().addAll(grafik, btnSimpan);
        HBox.setHgrow(kartuGrafik, Priority.ALWAYS);

        HBox isi = new HBox(JARAK, kartuRingkasan, kartuGrafik);
        VBox.setVgrow(isi, Priority.ALWAYS);

        tambah(isi);
    }

    @Override
    public String getNamaHalaman() {
        return LAPORAN;
    }

    // Dipanggil Controller 
    public void setRingkasan(String pendapatan, String transaksi, String porsi, String rataRata) {
        pendapatanInfo.setText(pendapatan);
        transaksiInfo.setText(transaksi);
        porsiInfo.setText(porsi);
        rataInfo.setText(rataRata);
    }

    public void setRincian(List<String> baris) {
        listRincian.getItems().setAll(baris);
    }

    // Data grafik: nama menu -> jumlah porsi
    public void setDataGrafik(Map<String, Integer> data) {
        grafik.getData().clear();

        XYChart.Series<String, Number> seri = new XYChart.Series<>();
        seri.setName("Porsi terjual");
        for (Map.Entry<String, Integer> entri : data.entrySet()) {
            seri.getData().add(new XYChart.Data<String, Number>(entri.getKey(), entri.getValue()));
        }
        grafik.getData().add(seri);
    }

    public Button getBtnSimpan() {
        return btnSimpan;
    }
}
