package Pertemuan13;
import java.util.Arrays;


public class Numbers10 {
    public static void main(String[] args) {
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        System.out.println("--- Arrays.toString(myNumbers[i]) ---");
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }

        System.out.println("\n--- Arrays.toString(myNumbers) (Pertanyaan 2) ---");
        System.out.println(Arrays.toString(myNumbers));

        System.out.println("\n--- Arrays.deepToString(myNumbers) (Pertanyaan 3) ---");
        System.out.println(Arrays.deepToString(myNumbers));

        System.out.println("\n--- Panjang setiap baris (Pertanyaan 5) ---");
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println("Panjang baris ke-" + (i + 1) + ": " + myNumbers[i].length);
        }

        System.out.println("\n--- Setelah myNumbers[0] = new int[7] (Pertanyaan 7) ---");
        myNumbers[0] = new int[7];
        System.out.println(myNumbers.length);
        System.out.println(myNumbers[0].length);
    }
}