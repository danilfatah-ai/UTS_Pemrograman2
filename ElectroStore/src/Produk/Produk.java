/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Produk;

import Interface.Diskonable;
/**
 *
 * @author SPC LIFE 5
 */
public abstract class Produk implements Diskonable {
    //Attribute
    private String kodeProduk;
    private String namaProduk;
    private double Harga;
    private int Stok;
    
    //Method
    public Produk(String kodeProduk, String namaProduk, double harga, int stok) {
        setKodeProduk(kodeProduk);
        setNamaProduk(namaProduk);
        setHarga(harga);
        setStok(stok);
    }
    
    public String getKodeProduk() {
        return kodeProduk;
    }

    public void setKodeProduk(String kodeProduk) {
        if (kodeProduk == null || kodeProduk.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode produk tidak boleh kosong!");
        }
        this.kodeProduk = kodeProduk.trim().toUpperCase();
    }
    
    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        if (namaProduk == null || namaProduk.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama produk tidak boleh kosong!");
        }
        this.namaProduk = namaProduk.trim();
    }
    
    public double getHarga() {
        return Harga;
    }

    public void setHarga(double harga) {
        if (harga <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari Rp 0!");
        }
        this.Harga = harga;
    }
    
    public int getStok() {
        return Stok;
    }

    public void setStok(int stok) {
        if (stok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif!");
        }
        this.Stok = stok;
    }
    
    public void kurangiStok(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah beli minimal 1!");
        }
        if (jumlah > this.Stok) {
            throw new IllegalArgumentException("Stok tidak mencukupi! Sisa stok: " + this.Stok);
        }
        this.Stok -= jumlah;
    }
    
    public abstract String getKategori();
    public abstract String getInfoTambahan();
    
    @Override
    public double gethargaAkhir() {
        return getHarga() - hitungDiskon();
    }
}
