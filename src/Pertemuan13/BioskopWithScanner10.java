package Pertemuan13;

import java.util.Scanner;
public class BioskopWithScanner10 {
    // Membaca bilangan bulat dari satu baris input; ulangi jika bukan angka
    static int bacaInt(Scanner sc, String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom;
        String nama, pilihan;
        String[][] penonton = new String[4][2];
        int menu;
        
        while (true) {
            System.out.print("Masukkan nama: ");
            nama = sc.nextLine();
            System.out.print("Masukkan baris: ");
            baris = sc.nextInt();
            System.out.print("Masukkan kolom: ");
            kolom = sc.nextInt();
            sc.nextLine();

            penonton[baris - 1][kolom - 1] = nama;

            System.out.print("Input penonton lainnya? (y/n): ");
            pilihan = sc.nextLine();

            if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
            //modifikasi nomor 2
                    do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            menu = bacaInt(sc, "Pilih menu: ");
            //modifikasi nomor 3

            switch (menu) {
                case 1:
                    while (true) {
                        System.out.print("Masukkan nama: ");
                        nama = sc.nextLine();

                        while (true) {
                            baris = bacaInt(sc, "Masukkan baris (1-" + penonton.length + "): ");
                            kolom = bacaInt(sc, "Masukkan kolom (1-" + penonton[0].length + "): ");

                            if (baris < 1 || baris > penonton.length
                                    || kolom < 1 || kolom > penonton[0].length) {
                                System.out.println("Baris atau kolom tidak tersedia! Silakan ulangi.");
                            } else if (penonton[baris - 1][kolom - 1] != null) {
                                System.out.println("Kursi sudah terisi oleh "
                                        + penonton[baris - 1][kolom - 1] + "! Pilih kursi lain.");
                            } else {
                                break;
                            }
                        }

                        penonton[baris - 1][kolom - 1] = nama;

                        System.out.print("Input penonton lainnya? (y/n): ");
                        pilihan = sc.nextLine();
                        if (pilihan.equalsIgnoreCase("n")) {
                            break;
                        }
                    }
                    break;

                case 2:
                    System.out.println("\nDaftar penonton:");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            String isi = (penonton[i][j] == null) ? "***" : penonton[i][j];
                            System.out.print(isi + "\t");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }
        } while (menu != 3);

        sc.close();
        }

    }
}
