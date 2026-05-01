package com.tgs1;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // 1. Deklarasi Variabel
        Scanner input = new Scanner(System.in);
        String golongan;
        int jamLembur;
        double gajiPokok = 0;
        double persenLembur = 0;
        double totalGaji;

        // 2. Input Data
        System.out.print("Masukkan Golongan (A/B/C): ");
        golongan = input.next().toUpperCase();

        System.out.print("Masukkan Jam Lembur: ");
        jamLembur = input.nextInt();

        // 3. Logika Menentukan Gaji Pokok
        if (golongan.equals("A")) {
            gajiPokok = 5000000;
        } else if (golongan.equals("B")) {
            gajiPokok = 6500000;
        } else if (golongan.equals("C")) {
            gajiPokok = 9500000;
        }

        // 4. Logika Menentukan Persentase Lembur
        if (jamLembur == 1) {
            persenLembur = 0.30;
        } else if (jamLembur == 2) {
            persenLembur = 0.32;
        } else if (jamLembur == 3) {
            persenLembur = 0.34;
        } else if (jamLembur == 4) {
            persenLembur = 0.36;
        } else if (jamLembur >= 5) {
            persenLembur = 0.38;
        } else {
            persenLembur = 0; // Jika tidak lembur
        }

        // 5. Kalkulasi Akhir
        double gajiLembur = gajiPokok * persenLembur;
        totalGaji = gajiPokok + gajiLembur;

        // 6. Output Hasil
        System.out.println("--- Hasil Perhitungan ---");
        System.out.println("Gaji Pokok   : Rp " + gajiPokok);
        System.out.println("Gaji Lembur  : Rp " + gajiLembur);
        System.out.println("Total Terima : Rp " + totalGaji);
    }
}
