package Pertemuan13;

import java.util.Scanner;

public class Survei10 {
    public static void main(String[] args) {
        Scanner Fariz = new Scanner(System.in);

        final int JML_RESPONDEN = 10;
        final int JML_PERTANYAAN = 6;
        int[][] survei = new int[JML_RESPONDEN][JML_PERTANYAAN];

     
        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survei[i].length; j++) {
                int jawaban;
                do {
                    System.out.print("  Jawaban pertanyaan " + (j + 1) + " (1-5): ");
                    jawaban = Fariz.nextInt();
                    if (jawaban < 1 || jawaban > 5) {
                        System.out.println("  Jawaban harus 1 sampai 5!");
                    }
                } while (jawaban < 1 || jawaban > 5);
                survei[i][j] = jawaban;
            }
        }

        // Rata-rata setiap responden (per baris)
        System.out.println("\n=== Rata-rata setiap responden ===");
        double totalKeseluruhan = 0;
        for (int i = 0; i < survei.length; i++) {
            double totalResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
            }
            totalKeseluruhan += totalResponden;
            System.out.printf("Responden %d: %.2f\n", (i + 1), totalResponden / survei[i].length);
        }

        // Rata-rata setiap pertanyaan (per kolom)
        System.out.println("\n=== Rata-rata setiap pertanyaan ===");
        for (int j = 0; j < survei[0].length; j++) {
            double totalPertanyaan = 0;
            for (int i = 0; i < survei.length; i++) {
                totalPertanyaan += survei[i][j];
            }
            System.out.printf("Pertanyaan %d: %.2f\n", (j + 1), totalPertanyaan / survei.length);
        }

        // Rata-rata keseluruhan
        System.out.println("\n=== Rata-rata keseluruhan ===");
        System.out.printf("%.2f\n", totalKeseluruhan / (JML_RESPONDEN * JML_PERTANYAAN));

        Fariz.close();
    }
}