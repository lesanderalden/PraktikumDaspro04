package Pertemuan15;
import java.util.Scanner;
public class Internet04 {
    public static void main(String[] args) {
        Scanner alden = new Scanner(System.in);
        double hasilUji[] = new double[5];
        int jumlahGagal= 0;
        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-"+(i+1)+" (Mbps): ");
            hasilUji[i] = alden.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        double rata = hitungRataRata(hasilUji, jumlahGagal);
        String status = tentukanStatus(rata);
        System.out.println("Rata-rata: "+rata+" Mbps");
        System.out.println("Status: "+status);
        alden.close();
    }

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;
        for (double nilai : hasilUji) {
            total += nilai;
        }
        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }

    public static String tentukanStatus(double rata) {
        String status;
        if (rata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }
        return status;
    }
}
