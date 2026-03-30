/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package latihanenkapsulasi;

import java.util.Scanner;

/**
 * Ini adalah kelas main untuk menguji kelas LinearEquation
 * @author ikman
 */
public class LatihanLinearEquation {

    public static void main(String[] args) {

        // Membuat objek Scanner untuk menerima input dari pengguna
        Scanner input = new Scanner(System.in);

        // Meminta pengguna memasukkan nilai a, b, c, d, e, f
        System.out.print("Masukkan nilai a: ");
        double a = input.nextDouble();

        System.out.print("Masukkan nilai b: ");
        double b = input.nextDouble();

        System.out.print("Masukkan nilai c: ");
        double c = input.nextDouble();

        System.out.print("Masukkan nilai d: ");
        double d = input.nextDouble();

        System.out.print("Masukkan nilai e: ");
        double e = input.nextDouble();

        System.out.print("Masukkan nilai f: ");
        double f = input.nextDouble();

        // Membuat objek LinearEquation menggunakan konstruktor berparameter
        LinearEquation persamaan = new LinearEquation(a, b, c, d, e, f);

        // Mengecek apakah persamaan memiliki solusi menggunakan method isSolvable()
        if (persamaan.isSolvable()) {
            System.out.println("Solusi x = " + persamaan.getX());
            System.out.println("Solusi y = " + persamaan.getY());
        } else {
            System.out.println("Persamaan tidak memiliki solusi");
        }

    }
}