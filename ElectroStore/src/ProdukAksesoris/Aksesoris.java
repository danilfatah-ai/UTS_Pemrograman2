/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProdukAksesoris;
import Produk.Produk;
/**
 *
 * @author SPC LIFE 5
 */
public class Aksesoris extends Produk {
    private String Kompatibilitas;
    
    public Aksesoris(String kodeProduk, String namaProduk, double harga, int stok, String kompatibilitas) {
        super(kodeProduk, namaProduk, harga, stok);
        setKompatibilitas(kompatibilitas);
    }
    
    public String getKompatibilitas() {
        return Kompatibilitas;
    }
    
    public void setKompatibilitas(String kompatibilitas) {
        if (kompatibilitas == null || kompatibilitas.trim().isEmpty()) {
            throw new IllegalArgumentException("Kompatibilitas perangkat wajib diisi!");
        }
        this.Kompatibilitas = kompatibilitas.trim();
    }
    
    @Override
    public String getKategori() {
        return "Aksesoris";
    }

    @Override
    public String getInfoTambahan() {
        return "Support: " + Kompatibilitas;
    }

    // Overriding perhitungan diskon khusus Aksesoris
    @Override
    public double hitungDiskon() {
        return getHarga() * 0.05; // Diskon flat 5%
    }
}
