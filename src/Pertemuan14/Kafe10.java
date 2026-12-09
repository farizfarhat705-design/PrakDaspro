package Pertemuan14;

import java.util.Scanner;

public class Kafe10 {
    public static void main(String[] args) {
    Scanner Fariz = new Scanner(System.in);

    System.out.print("Nama pelanggan : ");
    String nama = Fariz.nextLine();

    System.out.print("Member (y/n)   : ");
    boolean isMember = Fariz.next().equalsIgnoreCase("y");

    System.out.print("Jam kunjung    : ");
    int jam = Fariz.nextInt();

    System.out.println();
    Menu(nama, isMember, jam);
    
}

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat Datang," + namaPelanggan + "!");
        

        if (isMember) {
            System.out.println("Anda Adalah Member , dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }


        System.out.println("=====MENU RESTO KAFE=====");
        System.out.println("1. Kopi Hitam - Rp.15,000");
        System.out.println("2.Cappuccino - Rp.20,000");
        System.out.println("3.Latte - Rp.22,000");
        System.out.println("4.Teh Tarik - Rp.12,000");
        System.out.println("5.Roti Bakar - Rp.10,000");
        System.out.println("6.Mie Goreng - Rp.18,000");
        System.out.println("==========================");
        System.out.println("Silakan Pilih Menu Yang Anda Inginkan");

        public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
            int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000}

            int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
            return hargaTotal;
        }
        public static void main(String[] args) {
            Scanner Fariz = new Scanner(System.in);
            Menu("Andi" , true);

            System.out.print("\nMasukan nomor menu yang ingin Anda Pesan :");
            int pilihanMenu = Fariz.nextInt();
            System.out.print("Masukan Junmlah item yang ingin dipesan : ");
            int banyakItem = Fariz.nextInt();

            int totalBayar = hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);

            System.out.println("Total Harga untuk pesanan Anda: Rp" + totalBayar);
        }
        

    }
}
