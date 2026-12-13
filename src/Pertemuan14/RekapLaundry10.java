package Pertemuan14;

import java.util.Scanner;

public class RekapLaundry10 {
    static String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] harga = {6000, 8000, 5000, 12000};
    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static void inputData(int[][] data, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat " + layanan[i] + " hari " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data) {
        System.out.printf("%-14s %8s", "Layanan", "Harga/kg");
        for (String h : hari) System.out.printf("%8s", h);
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s %8d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) System.out.printf("%8d", data[i][j]);
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) total += data[idxLayanan][j];
        return total;
    }

    static void layananTertinggi(int[][] data) {
        int idx = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idx)) idx = i;
        }
        System.out.println("Layanan tertinggi: " + layanan[idx] + " (" + totalPerLayanan(data, idx) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0, max = -1;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) total += data[i][j];
            if (total > max) { max = total; idxMax = j; }
        }
        return idxMax;
    }

    static void tampilPendapatan(int[][] data) {
        int totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            totalSemua += pendapatan;
            System.out.printf("%-14s : Rp%,d%n", layanan[i], pendapatan);
        }
        System.out.printf("Total pendapatan : Rp%,d%n", totalSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] data = new int[4][6];
        inputData(data, sc);

        System.out.println();
        tampilTabel(data);
        System.out.println();
        for (int i = 0; i < data.length; i++)
            System.out.println("Total " + layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        System.out.println();
        layananTertinggi(data);
        System.out.println("Hari tersibuk    : " + hari[hariTersibuk(data)]);
        System.out.println();
        tampilPendapatan(data);
        sc.close();
    }
}