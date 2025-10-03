package com.mycompany.responsiuts.kanahayameilia;

public class Main {
    public static void main(String[] args) {
        // Objek dari kelas turunan
        Elektronik laptop = new Elektronik("Laptop", 15000000, 2);
        Makanan snack = new Makanan("Snack", 15000, "2023-12-30");

        PegawaiTetap budi = new PegawaiTetap("Budi", 5000000, 1000000);
        PegawaiKontrak andi = new PegawaiKontrak("Andi", 3000000, 12);

        // Tampilkan info Produk
        System.out.println("=== Output Produk ===");
        laptop.tampilkanInfo();

        // Tampilkan info Pegawai
        System.out.println("\n=== Output Pegawai ===");
        budi.tampilkanInfo();

        // Polimorfisme
        System.out.println("\n=== Output Polimorfisme ===");
        Produk p1 = snack;       // referensi induk -> objek turunan
        Pegawai p2 = andi;       // referensi induk -> objek turunan

        p1.tampilkanInfo();
        System.out.println();
        p2.tampilkanInfo();
    }
}