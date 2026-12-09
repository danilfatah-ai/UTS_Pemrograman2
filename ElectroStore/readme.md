# ElectroStore - Sistem Manajemen & Kasir (PBO Java)

**Nama:** [Isi Nama Lengkap Anda]  
**NIM:** [Isi NIM Anda]  
**Mata Kuliah:** Pemrograman Berorientasi Objek (PBO)

Aplikasi kasir berbasis **Java Swing** yang dirancang untuk menerapkan prinsip **Pemrograman Berorientasi Objek (PBO / OOP)** seperti *Class & Object*, *Attribute & Method*, *Encapsulation* (Enkapsulasi), *Inheritance* (Pewarisan), *Abstraction* (Abstraksi), *Interface*, dan *Polymorphism* (Polimorfisme).

---

## Fitur Utama

- **Manajemen Katalog Produk:** Menambahkan produk baru dengan kategori **Elektronik** atau **Aksesoris**, lengkap dengan validasi input (kode unik, nama tidak kosong, harga lebih dari Rp 0, stok tidak negatif, serta angka valid).
- **Aturan Diskon Otomatis:**
  - **Elektronik:** Mendapatkan diskon **10%** jika harga produk lebih dari **Rp 2.000.000**.
  - **Aksesoris:** Mendapatkan diskon flat **5%** untuk setiap pembelian produk aksesoris.
- **Perhitungan Harga Akhir & Stok Real-Time:** Menghitung harga akhir per unit, mengurangi stok otomatis saat transaksi berhasil, dan menolak pembelian jika stok tidak mencukupi.
- **Cetak Struk Transaksi:** Menampilkan detail transaksi (kode, nama, kategori, info tambahan, jumlah beli, subtotal, potongan diskon, dan total bayar) dalam format mata uang Rupiah (`id-ID`).
- **Data Awal (Seed Data):** Menyediakan 4 produk bawaan saat aplikasi dijalankan agar kasir dapat langsung menguji fitur transaksi.

---

## Struktur Package & Class

```text
src/
├── Interface/
│   └── Diskonable.java          # Interface kontrak perhitungan diskon dan harga akhir
├── Produk/
│   └── Produk.java              # Abstract class dasar seluruh produk & validasi atribut
├── ProdukElektronik/
│   └── Elektronik.java          # Subclass Produk dengan atribut garansiBulan & diskon elektronik
├── ProdukAksesoris/
│   └── Aksesoris.java           # Subclass Produk dengan atribut kompatibilitas & diskon aksesoris
└── GUI/
    └── MainGUI.java             # Antarmuka Swing (input produk, katalog tabel, kasir, struk)
```

---

## Class Diagram (UML)

```mermaid
classDiagram
    class Diskonable {
        <<interface>>
        +hitungDiskon() double
        +getHargaAkhir() double
    }

    class Produk {
        <<abstract>>
        -kodeProduk : String
        -namaProduk : String
        -harga : double
        -stok : int
        +Produk(kodeProduk, namaProduk, harga, stok)
        +getKodeProduk() String
        +setKodeProduk(kodeProduk : String) void
        +getNamaProduk() String
        +setNamaProduk(namaProduk : String) void
        +getHarga() double
        +setHarga(harga : double) void
        +getStok() int
        +setStok(stok : int) void
        +kurangiStok(jumlah : int) void
        +getKategori()* String
        +getInfoTambahan()* String
        +getHargaAkhir() double
    }

    class Elektronik {
        -garansiBulan : int
        +Elektronik(kodeProduk, namaProduk, harga, stok, garansiBulan)
        +getGaransiBulan() int
        +setGaransiBulan(garansiBulan : int) void
        +getKategori() String
        +getInfoTambahan() String
        +hitungDiskon() double
    }

    class Aksesoris {
        -kompatibilitas : String
        +Aksesoris(kodeProduk, namaProduk, harga, stok, kompatibilitas)
        +getKompatibilitas() String
        +setKompatibilitas(kompatibilitas : String) void
        +getKategori() String
        +getInfoTambahan() String
        +hitungDiskon() double
    }

    class MainGUI {
        -daftarProduk : ArrayList~Produk~
        +MainGUI()
        -initComponents() void
        -aksiTambahProduk() void
        -aksiBeliProduk() void
        -refreshTabel() void
        +main(args : String[]) void
    }

    Diskonable <|.. Produk : implements
    Produk <|-- Elektronik : extends
    Produk <|-- Aksesoris : extends
    MainGUI o-- Produk : manages
```

---

## Penerapan Konsep PBO

1. **Class & Object:** Terdiri dari 5 file class/interface (`Diskonable`, `Produk`, `Elektronik`, `Aksesoris`, dan `MainGUI`) yang diinstansiasi menjadi objek nyata saat aplikasi dijalankan.
2. **Attribute & Method:** Menggunakan atribut penyimpanan data serta method berparameter seperti `kurangiStok(int jumlah)` pada `Produk.java` dan `tampilkanStruk(...)` pada `MainGUI.java`.
3. **Encapsulation:** Atribut penting (`kodeProduk`, `namaProduk`, `harga`, `stok`, `garansiBulan`, `kompatibilitas`) menggunakan modifier `private` dengan getter dan setter yang dilengkapi validasi input.
4. **Inheritance:** `Elektronik` dan `Aksesoris` mewarisi atribut serta method umum dari superclass `Produk` menggunakan keyword `extends`.
5. **Abstraction:** `Produk` dideklarasikan sebagai `abstract class` dengan abstract method `getKategori()` dan `getInfoTambahan()` yang diimplementasikan oleh subclass.
6. **Interface:** `Diskonable` mendefinisikan kontrak `hitungDiskon()` dan `getHargaAkhir()` yang diimplementasikan oleh `Produk` menggunakan keyword `implements`.
7. **Polymorphism:**
   - *Method Overriding:* `Elektronik` dan `Aksesoris` meng-override `hitungDiskon()`, `getKategori()`, dan `getInfoTambahan()` sesuai aturan masing-masing.
   - *Runtime Polymorphism:* `ArrayList<Produk>` pada `MainGUI` menyimpan objek `Elektronik` dan `Aksesoris` dengan referensi superclass `Produk`, sehingga pemanggilan method menyesuaikan tipe objek saat runtime.

---

## Cara Menjalankan Program

1. Pastikan **JDK (Java Development Kit)** versi 8 atau lebih baru sudah terpasang.
2. **Melalui Apache NetBeans / IDE Java:**
   - Buka proyek `ElectroStore` (**File** -> **Open Project**).
   - Klik kanan pada `GUI/MainGUI.java`, lalu pilih **Run File** (`Shift + F6`).
3. **Melalui Terminal / Command Prompt (CMD):**
   - Masuk ke direktori `src`, lalu kompilasi seluruh package:
     ```bash
     javac Interface/*.java Produk/*.java ProdukElektronik/*.java ProdukAksesoris/*.java GUI/*.java
     ```
   - Jalankan aplikasi:
     ```bash
     java GUI.MainGUI
     ```