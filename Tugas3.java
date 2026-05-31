//==========================================================
// Nama	    : Agus Sutikno
// NIM	    : 052784116
// Prodi	: Sistem Informasi
// UPBJJ	: UT UPBJJ Jayapura
// Tugas	: Tugas 3 - Program Java Sederhana dengan Array
//===========================================================

import java.util.Scanner;

public class Tugas3 {
    public static void main(String[] args) {
        printHeader();

        Scanner input = new Scanner(System.in);

        // Deklarasi Array sesuai ketentuan Tugas 3
        double[] arrayGaji = { 5000000, 6500000, 9500000 };
        double[] arrayLembur = { 0.30, 0.32, 0.34, 0.36, 0.38 };

        String lanjutkan = "Y";

        // Loop keseluruhan perhitungan
        while (lanjutkan.equalsIgnoreCase("Y")) {
            System.out.println("\n--- Masukkan Data Karyawan ---");

            // 1. Input Nama dan Golongan
            String nama = "";
            System.out.print("Masukkan Nama Karyawan: ");
            while (nama.trim().isEmpty()) {
                nama = input.nextLine();
            } // Akan terus meminta input sampai namanya tidak kosong (untuk mengabaikan sisa
              // spasi enter)

            String golongan = "";
            double gajiPokok = 0;
            boolean golonganValid = false;

            while (!golonganValid) {
                System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
                golongan = input.next().toUpperCase();

                // Seleksi golongan menggunakan IF dan mengambil nilai dari Array
                if (golongan.equals("A")) {
                    gajiPokok = arrayGaji[0];
                    golonganValid = true;
                } else if (golongan.equals("B")) {
                    gajiPokok = arrayGaji[1];
                    golonganValid = true;
                } else if (golongan.equals("C")) {
                    gajiPokok = arrayGaji[2];
                    golonganValid = true;
                } else {
                    System.out.println("Error: Golongan tidak valid! Harap masukkan A, B, atau C.\n");
                }
            }

            // 2. Input Jam Lembur dengan perulangan hingga input valid
            int jamLembur = 0;
            boolean jamLemburValid = false;

            while (!jamLemburValid) {
                System.out.print("Masukkan Jumlah Jam Lembur: ");
                if (input.hasNextInt()) {
                    jamLembur = input.nextInt();
                    if (jamLembur >= 0) {
                        jamLemburValid = true;
                    } else {
                        System.out.println("Error: Jam lembur tidak boleh negatif!\n");
                    }
                } else {
                    System.out.println("Error: Jam lembur tidak boleh selain angka!\n");
                    input.next(); // Buang input yang salah
                }
            }

            // 3. Seleksi Persentase Lembur menggunakan IF dan mengambil nilai dari Array
            double persen = 0.0;
            if (jamLembur == 1) {
                persen = arrayLembur[0];
            } else if (jamLembur == 2) {
                persen = arrayLembur[1];
            } else if (jamLembur == 3) {
                persen = arrayLembur[2];
            } else if (jamLembur == 4) {
                persen = arrayLembur[3];
            } else if (jamLembur >= 5) {
                persen = arrayLembur[4];
            } else {
                persen = 0.0; // Jika 0 jam lembur
            }

            // 4. Hitung Gaji Lembur dan Total Penghasilan (Menggunakan Operator Matematika)
            double gajiLembur = gajiPokok * persen;
            double totalPenghasilan = gajiPokok + gajiLembur;

            // Tampilkan Output Rincian Gaji
            System.out.println("\n--------------------------------------------");
            System.out.println("Rincian Penghasilan Karyawan:");
            System.out.println("Nama Karyawan           : " + nama);
            System.out.println("Golongan Karyawan       : " + golongan);
            System.out.printf("Gaji Pokok              : Rp %,.0f%n", gajiPokok);
            System.out.println("Jam Lembur              : " + jamLembur + " jam");
            System.out.printf("Persentase Lembur       : %.0f%%%n", (persen * 100));
            System.out.printf("Gaji Lembur             : Rp %,.0f%n", gajiLembur);
            System.out.println("--------------------------------------------");
            System.out.printf("Total Penghasilan       : Rp %,.0f%n", totalPenghasilan);
            System.out.println("============================================");

            // Konfirmasi untuk menghitung lagi
            System.out.print("\nHitung jam lembur karyawan lagi? (Y/N): ");
            lanjutkan = input.next();
            if (lanjutkan.equalsIgnoreCase("Y")) {
                clearConsole();
                printHeader();
            }
        }

        System.out.println("\nTerima kasih telah menggunakan program ini.");
        input.close();
    }

    private static void clearConsole() {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // Jika tidak bisa membersihkan, abaikan saja
        }
    }

    private static void printHeader() {
        System.out.println("============================================");
        System.out.println("Nama    : Agus Sutikno");
        System.out.println("NIM     : 052784116");
        System.out.println("Prodi   : Sistem Informasi");
        System.out.println("Tugas 3 : Program Java Sederhana dengan Array");
        System.out.println("============================================\n");
    }
}
