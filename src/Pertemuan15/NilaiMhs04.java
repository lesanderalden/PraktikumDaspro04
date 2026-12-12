package Pertemuan15;
import java.util.Scanner;
public class NilaiMhs04 {
    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double na;
        na = (0.35 * kuis) + (0.15 * uts) + (0.3 * uas) + (0.2 * rataTugas);
        return na;
    }

    static String tentukanStatus(double na) {
        String status;
        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner alden = new Scanner(System.in);
        double uas, uts, kuis;
        double tugas[] = new double[5];
        double totalTugas = 0, rataTugas, na;
        int jumlahMhs = 0,jumlahLulus = 0, jumlahTidakLulus = 0;
        char tambah;
        String nama, status;

        do {
            totalTugas = 0;
            System.out.print("Masukkan nama: ");
            nama = alden.nextLine();
            jumlahMhs++;
            do {
                System.out.print("Masukkan nilai kuis: ");
                kuis = alden.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid");
                }
            } while (kuis < 0 || kuis > 100);
            do {
                System.out.print("Masukkan nilai uts: ");
                uts = alden.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid");
                }
            } while (uts < 0 || uts > 100);
            do {
                System.out.print("Masukkan nilai uas: ");
                uas = alden.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid");
                }
            } while (uas < 0 || uas > 100);
            
            for (int i = 0; i < tugas.length; i++) {
                do {
                    System.out.print("Masukkan nilai tugas "+(i+1)+": ");
                    tugas[i] = alden.nextDouble();
                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tidak valid");
                    }
                } while (tugas[i] < 0 || tugas[i] > 100);
                totalTugas += tugas[i];
            }
            rataTugas = totalTugas / tugas.length;
            System.out.println("Rata tugas: "+rataTugas);
            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            System.out.println("Nilai Akhir "+nama+": "+na);
            status = tentukanStatus(na);
            System.out.println("Status kelulusan "+nama+": "+status);
            if (status.equalsIgnoreCase("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            System.out.print("Apakah ingin menambah mahasiswa? (y/t): ");
            tambah = alden.next().charAt(0);
            alden.nextLine();
        } while (tambah == 'y' || tambah == 'Y' );
        System.out.println("Jumlah mahasiswa: "+jumlahMhs);
        System.out.println("Jumlah mahasiswa lulus: "+jumlahLulus);
        System.out.println("Jumlah mahasiswa tidak lulus: "+jumlahTidakLulus);
        alden.close();
    }
}
