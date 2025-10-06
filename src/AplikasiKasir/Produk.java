/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AplikasiKasir;

/**
 *
 * @author Nazwajafni
 */
public class Produk {
    // Variabel global (field)
    private String nama;
    private double harga;
    private int stok;

    // Konstanta static final
    public static final double PAJAK = 0.1;

    // Constructor
    public Produk(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Method untuk kurangi stok
    public void kurangiStok(int jumlah) {
        if (stok >= jumlah) {
            stok -= jumlah;
        } else {
            System.out.println("Stok tidak mencukupi!");
        }
    }

    // Manipulasi String → huruf besar
    public String getNamaUpper() {
        return nama.toUpperCase();
    }

    @Override
    public String toString() {
        return nama + " - Rp" + harga + " (Stok: " + stok + ")";
    }
}
