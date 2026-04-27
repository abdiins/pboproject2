/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

/**
 *
 * @author USER
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        // Object dari Constructor 1 (tanpa parameter)
        Produk p1 = new Produk();
        p1.tampilkanInfo();
        System.out.println("Status Stok : " + p1.getStatusStok());
        System.out.println("Harga Diskon: Rp " + p1.getHargaDiskon());

        System.out.println();

        // Object dari Constructor 2 (dengan parameter)
        Produk p2 = new Produk("Laptop ASUS", "Elektronik", 25, 8500000.0);
        p2.tampilkanInfo();
        System.out.println("Status Stok : " + p2.getStatusStok());
        System.out.println("Harga Diskon: Rp " + p2.getHargaDiskon());
    }
}
