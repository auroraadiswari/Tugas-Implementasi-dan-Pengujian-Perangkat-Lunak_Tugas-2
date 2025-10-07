/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package determinetriangle;

import java.util.Scanner;
/**
 *
 * @author user
 */
public class DetermineTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char ulang;

        do {
            double a, b, c;

            System.out.println("\n=== PROGRAM DETERMINE TRIANGLE ===");
            System.out.println("1. Input manual");
            System.out.println("2. Generate acak (selalu valid)");
            System.out.print("Pilih mode (1/2): ");
            int mode = input.nextInt();

            if (mode == 1) {
                // --- INPUT MANUAL ---
                System.out.print("Masukkan tiga sisi segitiga (pisahkan dengan spasi): ");
                a = input.nextDouble();
                b = input.nextDouble();
                c = input.nextDouble();
            } else {
                // --- RANDOM MODE ---
                a = generateRandom();
                b = generateRandom();
                c = generateRandom();
                // pastikan syarat segitiga terpenuhi
                while (a + b <= c || a + c <= b || b + c <= a) {
                    a = generateRandom();
                    b = generateRandom();
                    c = generateRandom();
                }
                System.out.printf("Sisi acak: a = %.2f, b = %.2f, c = %.2f%n", a, b, c);
            }

            // --- CEK VALIDITAS ---
            if (a <= 0 || b <= 0 || c <= 0) {
                System.out.println("Tidak ada segitiga dapat dibangun (ada sisi negatif atau nol).");
            } else {
                double max = Math.max(a, Math.max(b, c));
                double min1, min2;
                if (max == a) {
                    min1 = b; min2 = c;
                } else if (max == b) {
                    min1 = a; min2 = c;
                } else {
                    min1 = a; min2 = b;
                }

                if (max >= min1 + min2) {
                    System.out.println("Tidak ada segitiga dapat dibangun.");
                } else if (isEqual(a, b) && isEqual(b, c)) {
                    System.out.println("Segitiga SAMA SISI (EQUILATERAL).");
                } else if (isEqual(a, b) || isEqual(b, c) || isEqual(a, c)) {
                    System.out.println("Segitiga SAMA KAKI (ISOSCELES).");
                } else if (Math.abs(max * max - (min1 * min2 + min2 * min2)) < 0.0001) {
                    System.out.println("Segitiga SIKU-SIKU (RIGHT TRIANGLE).");
                } else {
                    System.out.println("Segitiga BEBAS (SCALENE).");
                }
            }

            System.out.print("\nCoba lagi? (y/n): ");
            ulang = input.next().charAt(0);

        } while (ulang == 'y' || ulang == 'Y');

        System.out.println("\nTerima kasih telah menggunakan program ini!");
        input.close();
    }

    // Fungsi pembanding dengan toleransi 1%
    static boolean isEqual(double x, double y) {
        double tolerance = 0.01 * Math.max(x, y);
        return Math.abs(x - y) <= tolerance;
    }

    // Fungsi buat angka acak 1–10
    static double generateRandom() {
        return Math.random() * 9 + 1; // dari 1 s.d. 10
    }
}
