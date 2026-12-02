package Pertemuan13;
import java.util.Scanner;
public class Tugas {
    public static void main(String[] args) {
        Scanner alden = new Scanner(System.in);
        int jmlResponden = 10;
        int jmlPertanyaan = 6;
        int[][] survey = new int[jmlResponden][jmlPertanyaan];

        System.out.println("=== INPUT HASIL SURVEY (nilai 1-5) ===");
        for (int i = 0; i < jmlResponden; i++) {
            System.out.println("\nResponden ke-" + (i + 1));
            for (int j = 0; j < jmlPertanyaan; j++) {
                int nilai;
                do {
                    System.out.print("  Pertanyaan " + (j + 1) + " : ");
                    nilai = alden.nextInt();
                    if (nilai < 1 || nilai > 5) {
                        System.out.println("  Nilai harus 1-5, silakan ulangi!");
                    }
                } while (nilai < 1 || nilai > 5);
                survey[i][j] = nilai;
            }
        }

        System.out.println("\n======== RATA-RATA SETIAP RESPONDEN ========");
        for (int i = 0; i < jmlResponden; i++) {
            int total = 0;
            for (int j = 0; j < jmlPertanyaan; j++) {
                total += survey[i][j];
            }
            double rata = (double) total / jmlPertanyaan;
            System.out.printf("Responden %d : %.2f%n", (i + 1), rata);
        }

        System.out.println("\n======== RATA-RATA SETIAP PERTANYAAN ========");
        for (int j = 0; j < jmlPertanyaan; j++) {
            int total = 0;
            for (int i = 0; i < jmlResponden; i++) {
                total += survey[i][j];
            }
            double rata = (double) total / jmlResponden;
            System.out.printf("Pertanyaan %d : %.2f%n", (j + 1), rata);
        }

        int totalSemua = 0;
        for (int i = 0; i < jmlResponden; i++) {
            for (int j = 0; j < jmlPertanyaan; j++) {
                totalSemua += survey[i][j];
            }
        }
        double rataKeseluruhan = (double) totalSemua / (jmlResponden * jmlPertanyaan);
        System.out.println("\n======== RATA-RATA KESELURUHAN ========");
        System.out.printf("Rata-rata seluruh data : %.2f%n", rataKeseluruhan);

        alden.close();
    }
}