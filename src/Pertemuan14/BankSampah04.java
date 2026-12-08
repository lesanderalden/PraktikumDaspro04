package Pertemuan14;
import java.util.Scanner;
public class BankSampah04 {
    static Scanner alden = new Scanner(System.in);

    public static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < setoran.length; i++) {
            System.out.print("Berat setoran nasabah ke-"+(i+1)+" (kg): ");
            setoran[i] = alden.nextDouble();
        }
        return setoran;
    }

    public static void tampilSetoran(double[] setoran) {
        System.out.println("======== Data Setoran ========");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah "+(i+1)+": "+setoran[i]+" kg");
        }
    }

    public static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    public static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    public static int nasabahTerbanyak(double[] setoran) {
        int indeks = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeks]) {
                indeks = i;
            }
        }
        return indeks;
    }

    public static void main(String[] args) {
        double hargaPerKg = 3000;
        System.out.print("Masukkan jumlah nasabah: ");
        int n = alden.nextInt();
        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0");
            return;
        }
        double[] setoran = inputSetoran(n);
        tampilSetoran(setoran);
        System.out.println("Total setoran: "+totalSetoran(setoran)+" kg");
        System.out.println("======== Saldo Nasabah ========");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah "+(i+1)+": Rp"+hitungSaldo(setoran[i], hargaPerKg));
        }

        int terbanyak = nasabahTerbanyak(setoran);
        System.out.println("Setoran terbesar: Nasabah "+(terbanyak + 1)+" ("+setoran[terbanyak]+" kg)");
        alden.close();
    }
}