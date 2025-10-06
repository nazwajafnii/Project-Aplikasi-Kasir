/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AplikasiKasir;

/**
 *
 * @author Nazwajafni
 */
import java.util.Scanner;
public class Transaksi {
 private Produk[] daftarProduk;

    // Untuk simpan detail belanja (array sederhana)
    private String[] keranjangNama = new String[100];
    private int[] keranjangJumlah = new int[100];
    private double[] keranjangSubtotal = new double[100];
    private int indexKeranjang = 0;

    // Constructor
    public Transaksi(Produk[] daftarProduk) {
        this.daftarProduk = daftarProduk;
    }

    // Method tampilkan produk
    public void tampilkanProduk() {
        System.out.println("=== DAFTAR PRODUK ===");
        for (int i = 0; i < daftarProduk.length; i++) {
            System.out.println((i + 1) + ". " + daftarProduk[i]);
        }
    }

    // Method proses beli produk
    public void beliProduk() {
        Scanner input = new Scanner(System.in);
        double total = 0;
        
        while (true) {
            tampilkanProduk();
            System.out.print("Pilih nomor produk (0 untuk selesai): ");

            int pilih;
            try {
                pilih = input.nextInt(); 
            } catch (Exception e) {
                System.out.println("Input tidak valid! Harap masukkan angka.");
                input.nextLine(); // clear buffer
                continue;
            }

            if (pilih == 0) break;
            

            if (pilih > 0 && pilih <= daftarProduk.length) {
                System.out.print("Jumlah beli: ");
                int jumlah = input.nextInt();

                Produk p = daftarProduk[pilih - 1];

                // Kondisional if-else
                if (jumlah <= p.getStok()) {
                    p.kurangiStok(jumlah);
                    double subtotal = p.getHarga() * jumlah;
                    total += subtotal;

                    // Simpan ke keranjang
                    keranjangNama[indexKeranjang] = p.getNama();
                    keranjangJumlah[indexKeranjang] = jumlah;
                    keranjangSubtotal[indexKeranjang] = subtotal;
                    indexKeranjang++;

                    System.out.println("Ditambahkan: " + jumlah + " x " + p.getNamaUpper());
                } else {
                    System.out.println("Stok tidak cukup!");
                }
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }
        input.close();
        cetakStruk(total);
    }

    // Cetak struk
    private void cetakStruk(double total) {
        double pajak = total * Produk.PAJAK;
        double grandTotal = total + pajak;

        System.out.println("\n=== STRUK BELANJA ===");
        for (int i = 0; i < indexKeranjang; i++) {
            System.out.println(keranjangNama[i] + " x" + keranjangJumlah[i] + 
                               " = Rp" + keranjangSubtotal[i]);
        }
        System.out.println("-------------------------");
        System.out.println("Total belanja : Rp" + total);
        System.out.println("Pajak (10%)   : Rp" + pajak);
        System.out.println("Grand Total   : Rp" + grandTotal);
        System.out.println("=========================");
        System.out.println("Terima kasih sudah berbelanja!");
    }
}
