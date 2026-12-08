package Pertemuan14;
import java.util.Scanner;
public class RekapLaundry04 {
    static Scanner alden = new Scanner(System.in);

    public static void inputData(int[][] data, String[] namaLayanan, String[] namaHari) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan "+namaLayanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat cucian hari "+namaHari[j]+" (kg): ");
                data[i][j] = alden.nextInt();
            }
        }
    }

    public static void tampilData(int[][] data, String[] namaLayanan, int[] hargaPerKg, String[] namaHari) {
        System.out.println("======== Data Cucian (kg) ========");
        System.out.print("Layanan\t\tHarga\t");
        for (String hari : namaHari) {
            System.out.print(hari+"\t");
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.print(namaLayanan[i]+"\t");
            if (namaLayanan[i].length() < 8) {
                System.out.print("\t");
            }
            System.out.print("Rp"+hargaPerKg[i]+"\t");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j]+"\t");
            }
            System.out.println();
        }
    }

    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int berat : data[idxLayanan]) {
            total += berat;
        }
        return total;
    }

    public static void layananTertinggi(int[][] data, String[] namaLayanan) {
        int indeks = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, indeks)) {
                indeks = i;
            }
        }
        System.out.println("Layanan tertinggi: "+namaLayanan[indeks]+" ("+totalPerLayanan(data, indeks)+" kg)");
    }

    public static int hariTersibuk(int[][] data) {
        int indeks = 0, totalTerbesar = 0;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (total > totalTerbesar) {
                totalTerbesar = total;
                indeks = j;
            }
        }
        return indeks;
    }

    public static void tampilPendapatan(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        int totalPendapatan = 0;
        System.out.println("======== Pendapatan ========");
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.println(namaLayanan[i]+": Rp"+pendapatan);
        }
        System.out.println("Total pendapatan: Rp"+totalPendapatan);
    }

    public static void main(String[] args) {
        String[] namaLayanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] hargaPerKg = {6000, 8000, 5000, 12000};
        String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[namaLayanan.length][namaHari.length];
        inputData(data, namaLayanan, namaHari);
        tampilData(data, namaLayanan, hargaPerKg, namaHari);
        System.out.println("======== Total per Layanan ========");
        for (int i = 0; i < data.length; i++) {
            System.out.println(namaLayanan[i]+": "+totalPerLayanan(data, i)+" kg");
        }
        layananTertinggi(data, namaLayanan);

        int tersibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: "+namaHari[tersibuk]);
        tampilPendapatan(data, namaLayanan, hargaPerKg);
        alden.close();
    }
}