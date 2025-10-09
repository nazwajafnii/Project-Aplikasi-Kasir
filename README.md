A. Deskripsi Program

Program Aplikasi Kasir ini dibuat menggunakan konsep Pemrograman Berorientasi Objek (PBO) dalam bahasa Java.
Aplikasi ini menampilkan daftar produk, memproses pembelian, menghitung total harga beserta pajak, serta mencetak struk belanja.
Program ini menerapkan konsep class, object, array, method, dan exception handling untuk menggambarkan alur transaksi secara efisien dan terstruktur.

Fitur utama:
- Manajemen produk (nama, harga, stok)
- Proses transaksi pembelian
- Perhitungan subtotal, pajak, dan total
- Cetak struk belanja

B. Contoh Penggunaan Fitur Utama

     public static void main(String[] args) {
        // Array produk (stok awal)
        Produk[] produkList = {
            new Produk("Sabun", 5000, 10),
            new Produk("Shampoo", 15000, 5),
            new Produk("Pasta Gigi", 12000, 8),
            new Produk("Minyak Goreng", 20000, 3)
        };
        
    Transaksi transaksi = new Transaksi(produkList);
    transaksi.beliProduk();
}

C. Contoh Outputnya (simulasi input):

=== DAFTAR PRODUK ===
1. Sabun - Rp5000.0 (Stok: 10)
2. Shampoo - Rp15000.0 (Stok: 5)
3. Pasta Gigi - Rp12000.0 (Stok: 8)
4. Minyak Goreng - Rp20000.0 (Stok: 3)
Pilih nomor produk (0 untuk selesai): 1
Jumlah beli: 2
Ditambahkan: 2 x SABUN
Pilih nomor produk (0 untuk selesai): 0

=== STRUK BELANJA ===
Sabun x2 = Rp10000.0
-------------------------
Total belanja : Rp10000.0
Pajak (10%)   : Rp1000.0
Grand Total   : Rp11000.0
=========================
Terima kasih sudah berbelanja!

D. Desain Class/Struktur Program
1. Produk.java
  a. Menyimpan data produk: nama, harga, dan stok.
  b. Memiliki konstanta PAJAK = 0.1.
  c. Menyediakan method:
      getNama(), getHarga(), getStok()
      getNama(), getHarga(), getStok()
      getNamaUpper() → mengubah nama produk menjadi huruf besar.
      toString() → menampilkan informasi produk.
2. Transaksi.java
   a. Mengatur seluruh proses transaksi pembelian.
   b. Menyimpan data keranjang belanja menggunakan array (keranjangNama,     keranjangJumlah, keranjangSubtotal).
   c. Method utama:
       tampilkanProduk() → menampilkan daftar produk.
       beliProduk() → meminta input user, memproses pembelian, dan menghitung total.
       cetakStruk(double total) → menampilkan struk lengkap dengan pajak dan grand total.
4. StokHabisException.java
   a. Custom Exception untuk menangani error saat stok produk tidak mencukupi.
   b. Mewarisi class Exception.
6. Main.java
   a. Berisi method main() sebagai titik awal program.
   b. Membuat array berisi beberapa produk awal.
   c. Membuat objek Transaksi dan menjalankan beliProduk().
   
E. Konsep Pemrograman yang Diterapkan
1. Class & Object
Produk, Transaksi, StokHabisException, dan Main merupakan contoh penerapan class dan object.
2. Constructor
Digunakan untuk menginisialisasi data produk.
3. Variabel & Konstanta
Contohnya harga, stok, dan PAJAK = 0.1.
4. Array
Menyimpan daftar produk dan keranjang belanja.
5. Looping
Menampilkan daftar produk dan mengulangi input pembelian.
6. Percabangan (if-else)
Mengecek apakah stok mencukupi.
7. Exception Handling
Menangani input tidak valid dan stok habis dengan try-catch.
8. Package
Semua class berada dalam package AplikasiKasir.

F. Contoh Output Program

=== DAFTAR PRODUK ===
1. Sabun - Rp5000.0 (Stok: 10)
2. Shampoo - Rp15000.0 (Stok: 5)
3. Pasta Gigi - Rp12000.0 (Stok: 8)
4. Minyak Goreng - Rp20000.0 (Stok: 3)
Pilih nomor produk (0 untuk selesai): 1
Jumlah beli: 2
Ditambahkan: 2 x SABUN
Pilih nomor produk (0 untuk selesai): 0

=== STRUK BELANJA ===
Sabun x2 = Rp10000.0
-------------------------
Total belanja : Rp10000.0
Pajak (10%)   : Rp1000.0
Grand Total   : Rp11000.0
=========================
Terima kasih sudah berbelanja!

Berikut Link YouTube: https://youtu.be/MAseLxWMMdk

