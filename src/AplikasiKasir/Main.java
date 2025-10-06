/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AplikasiKasir;

/**
 *
 * @author Nazwajafni
 */
public class Main {
    public static void main(String[] args) {
        // Array produk (stok awal)
        Produk[] produkList = {
            new Produk("Sabun", 5000, 10),
            new Produk("Shampoo", 15000, 5),
            new Produk("Pasta Gigi", 12000, 8),
            new Produk("Minyak Goreng", 20000, 3)
        };

        // Buat transaksi
        Transaksi transaksi = new Transaksi(produkList);

        // Jalankan proses beli
        transaksi.beliProduk();
    }
}

