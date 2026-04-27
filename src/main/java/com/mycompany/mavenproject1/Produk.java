/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author USER
 */
public class Produk {
    // Atribut
    String namaProduk;
    String kategori;
    int stok;
    double harga;

    // Constructor 1 - tanpa parameter
    public Produk() {
        this.namaProduk = "Tidak Diketahui";
        this.kategori = "-";
        this.stok = 0;
        this.harga = 0.0;
    }

    // Constructor 2 - dengan parameter
    public Produk(String namaProduk, String kategori, int stok, double harga) {
        this.namaProduk = namaProduk;
        this.kategori = kategori;
        this.stok = stok;
        this.harga = harga;
    }

    // Method TANPA nilai balik (void)
    public void tampilkanInfo() {
        System.out.println("===== Data Produk =====");
        System.out.println("Nama Produk : " + namaProduk);
        System.out.println("Kategori    : " + kategori);
        System.out.println("Stok        : " + stok);
        System.out.println("Harga       : Rp " + harga);
    }

    // Method DENGAN nilai balik (return String)
    public String getStatusStok() {
        if (stok >= 50) {
            return "Stok Aman";
        } else if (stok >= 10) {
            return "Stok Terbatas";
        } else {
            return "Stok Habis / Kritis";
        }
    }

    // Method DENGAN nilai balik (return double)
    public double getHargaDiskon() {
        return harga * 0.9; // diskon 10%
    }
}
