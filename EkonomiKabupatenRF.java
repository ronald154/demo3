package Tugas3;

import java.util.ArrayList;
import java.util.Scanner;


class Sektor {
    String nama;
    int pekerja;
    double kontribusi;

    Sektor(String nama, int pekerja, double kontribusi) {
        this.nama = nama;
        this.pekerja = pekerja;
        this.kontribusi = kontribusi;
    }
}

public class EkonomiKabupatenRF {
    ArrayList<Sektor> data = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new EkonomiKabupatenRF().menu();
    }

    // Refactoring 3: Modularisasi — setiap fitur dipisah
    void menu() {
        int pilih;
        do {
            System.out.println("\n=== Sistem Ekonomi Kabupaten ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Lihat Data");
            System.out.println("3. Total Kontribusi");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();

            switch (pilih) {
                case 1 -> tambah();
                case 2 -> tampil();
                case 3 -> total();
                case 4 -> System.out.println("Terima kasih!");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 4);
    }

    void tambah() {
        System.out.print("Nama sektor: ");
        String n = sc.next();
        System.out.print("Jumlah pekerja: ");
        int p = sc.nextInt();
        System.out.print("Kontribusi (miliar): ");
        double k = sc.nextDouble();
        data.add(new Sektor(n, p, k)); // Refactoring 4: gunakan ArrayList
        System.out.println("Data ditambahkan!");
    }

    void tampil() {
        if (data.isEmpty()) System.out.println("Belum ada data!");
        else {
            for (Sektor s : data)
                System.out.println(s.nama + " | " + s.pekerja + " pekerja | " + s.kontribusi + " miliar");
        }
    }

    void total() {
        double total = 0;
        for (Sektor s : data) total += s.kontribusi;
        System.out.println("Total kontribusi: " + total + " miliar");
    }
}
