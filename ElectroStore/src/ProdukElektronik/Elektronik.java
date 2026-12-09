/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProdukElektronik;
import Produk.Produk;
/**
 *
 * @author SPC LIFE 5
 */
public class Elektronik extends Produk {
    private int garansiBulan;
    
   public Elektronik(String kodeProduk, String namaProduk, double harga, int stok, int garansiBulan) {
        super(kodeProduk, namaProduk, harga, stok);
        setGaransiBulan(garansiBulan);
   }
   
   public int getGaransiBulan() {
        return garansiBulan;
   }
   
   public void setGaransiBulan(int garansiBulan) {
        if (garansiBulan < 0) {
            throw new IllegalArgumentException("Masa garansi tidak boleh negatif!");
        }
        this.garansiBulan = garansiBulan;
    }
   
   @Override
    public String getKategori() {
        return "Elektronik";
    }
    
    @Override
    public String getInfoTambahan() {
        return "Garansi: " + garansiBulan + " Bulan";
    }
    
    @Override
    public double hitungDiskon() {
        if (getHarga() > 2000000) {
            return getHarga() * 0.10; // Diskon 10%
        }
        return 0;
    }
}