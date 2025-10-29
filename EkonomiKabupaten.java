package Tugas3;

import java.util.Scanner;



public class EkonomiKabupaten {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] sektor = new String[100];
        int[] pekerja = new int[100];
        double[] kontribusi = new double[100];
        int jumlah = 0;
        int pilih = 0;

        while (pilih != 4) {
            System.out.println("\n=== Sistem Ekonomi Kabupaten ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Lihat Data");
            System.out.println("3. Total Kontribusi");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();

            if (pilih == 1) {
                System.out.print("Nama sektor: ");
                sektor[jumlah] = sc.next();
                System.out.print("Jumlah pekerja: ");
                pekerja[jumlah] = sc.nextInt();
                System.out.print("Kontribusi (miliar): ");
                kontribusi[jumlah] = sc.nextDouble();
                jumlah++;
            } else if (pilih == 2) {
                for (int i = 0; i < jumlah; i++) {
                    System.out.println(sektor[i] + " | " + pekerja[i] + " pekerja | " + kontribusi[i] + " miliar");
                }
            } else if (pilih == 3) {
                double total = 0;
                for (int i = 0; i < jumlah; i++) total += kontribusi[i];
                System.out.println("Total kontribusi: " + total + " miliar");
            } else if (pilih == 4) {
                System.out.println("Terima kasih!");
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }
        sc.close();
    }
}
