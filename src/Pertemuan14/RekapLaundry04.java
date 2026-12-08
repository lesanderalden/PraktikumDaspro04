package Pertemuan14;
import java.util.Scanner;
public class RekapLaundry04 {
    static Scanner alden = new Scanner(System.in);

    public static void inputLayanan(String[] namaLayanan, int[] hargaPerKg) {
        for (int i = 0; i < namaLayanan.length; i++) {
            alden.nextLine();
            System.out.print("Nama layanan ke-"+(i+1)+": ");
            namaLayanan[i] = alden.nextLine();
            System.out.print("Harga per kg: ");
            hargaPerKg[i] = alden.nextInt();
        }
    }

    public static void inputData(int[][] data, String[] namaLayanan) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan "+namaLayanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat cucian Hari ke-"+(j+1)+" (kg): ");
                data[i][j] = alden.nextInt();
            }
        }
    }

    public static void tampilData(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        System.out.println("======== Data Cucian (kg) ========");
        System.out.print("Layanan\t\tHarga\t\t");
        for (int j = 0; j < data[0].length; j++) {
            System.out.print("Hari ke-"+(j+1)+"\t");
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.print(namaLayanan[i]+"\t");
            if (namaLayanan[i].length() < 8) {
                System.out.print("\t");
            }
            String harga = "Rp"+hargaPerKg[i];
            System.out.print(harga+"\t");
            if (harga.length() < 8) {
                System.out.print("\t");
            }
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j]+"\t\t");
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
        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = alden.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = alden.nextInt();
        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan hari harus lebih dari 0");
            return;
        }

        String[] namaLayanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];
        inputLayanan(namaLayanan, hargaPerKg);
        inputData(data, namaLayanan);
        tampilData(data, namaLayanan, hargaPerKg);
        System.out.println("======== Total per Layanan ========");
        for (int i = 0; i < data.length; i++) {
            System.out.println(namaLayanan[i]+": "+totalPerLayanan(data, i)+" kg");
        }
        layananTertinggi(data, namaLayanan);

        int tersibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-"+(tersibuk+1));
        tampilPendapatan(data, namaLayanan, hargaPerKg);
        alden.close();
    }
}