package Jobsheet12;

import java.util.Scanner;

public class Kafe10 {
    static int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

    // Percobaan 1 (Q1): fungsi tanpa parameter yang mengembalikan nilai
    public static int jumlahMenu() {
        return 6;
    }

    // Percobaan 1 + 2 + tugas 4a: parameter namaPelanggan, isMember, jamKunjung
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan (0 = selesai).");
    }

    // Percobaan 3
    public static int hitungTotalHarga10(int pilihanMenu, int banyakItem) {
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    // Percobaan 3 no.4: perkalian dulu baru dibagi 100 supaya tidak terpotong
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskon = 0;
        if (kodePromo.equals("DISKON50")) {
            diskon = total * 50 / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskon = total * 30 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }
        if (isMember) {
            diskon += total * 10 / 100;
        }
        return diskon;
    }

   
    }
}