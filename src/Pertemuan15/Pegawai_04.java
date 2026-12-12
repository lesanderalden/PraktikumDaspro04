package Pertemuan15;
import java.util.Scanner;
public class Pegawai_04 {
    public static int cariJamTerbanyak(int... jam) {
        int terbanyak = jam[0];
        for (int i = 0; i < jam.length; i++) {
            if (jam[i] > terbanyak) {
                terbanyak = jam[i];
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int total) {
        String status;
        if (total > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner alden = new Scanner(System.in);
        int totalHari[] = new int[5];
        int totalSemua = 0;
        int hariTertinggi = -1;
        int indexTertinggi = -1;

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = alden.nextInt();
        alden.nextLine();

        int jamKerja[][] = new int[jumlahPegawai][5];
        String namaPegawai[] = new String[jumlahPegawai];
        System.out.println("========== DATA PEGAWAI ==========");

        for (int i = 0; i < jamKerja.length; i++) {
            int total = 0;
            if (i > 0) {
                System.out.println("=========================================");
            }
            System.out.print("Masukkan nama pegawai "+(i+1)+": ");
            namaPegawai[i] = alden.nextLine();

            for (int j = 0; j < jamKerja[i].length; j++) {
                if (j == 0) {
                    System.out.println("-----------------------------------------");
                }
                do {
                    System.out.print("Masukkan jam kerja hari ke-"+(j+1)+" (0-12): ");
                    jamKerja[i][j] = alden.nextInt();
                    alden.nextLine();
                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);
                total += jamKerja[i][j];
                totalSemua += jamKerja[i][j];
                totalHari[j] += jamKerja[i][j];
            }
            int tertinggi = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(total);
            System.out.println("Jam kerja tertinggi "+namaPegawai[i]+" dalam sehari: "+tertinggi+" jam");
            System.out.println("Total jam kerja: "+total);
            System.out.println("Status: "+status);
        }
        for (int i = 0; i < totalHari.length; i++) {
            if (totalHari[i] > hariTertinggi) {
                hariTertinggi = totalHari[i];
                indexTertinggi = i+1;
            }
        }
        System.out.println("===========================================");
        System.out.println("Total jam kerja seluruh pegawai: "+totalSemua);
        System.out.println("Hari dengan jam kerja tertinggi: Hari ke-"+indexTertinggi);
        alden.close();
    }
}
