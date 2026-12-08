package Pertemuan14;
import java.util.Scanner;
public class KubusLimas04 {

    public static int luasPersegi(int s) {
        return s * s;
    }

    public static int volumeKubus(int s) {
        return luasPersegi(s) * s;
    }

    public static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    public static double volumeLimasPersegi(int s, int t) {
        return luasPersegi(s) * t / 3.0;
    }

    public static void main(String[] args) {
        Scanner alden = new Scanner(System.in);
        int pilihan;
        do {
            System.out.println("\n===== MENU BANGUN RUANG =====");
            System.out.println("1. Volume kubus");
            System.out.println("2. Luas permukaan kubus");
            System.out.println("3. Volume limas persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = alden.nextInt();
            switch (pilihan) {
                case 1: {
                    System.out.print("Masukkan sisi: ");
                    int s = alden.nextInt();
                    System.out.println("Volume kubus: " + volumeKubus(s));
                    break;
                }
                case 2: {
                    System.out.print("Masukkan sisi: ");
                    int s = alden.nextInt();
                    System.out.println("Luas permukaan kubus: " + luasPermukaanKubus(s));
                    break;
                }
                case 3: {
                    System.out.print("Masukkan sisi alas: ");
                    int s = alden.nextInt();
                    System.out.print("Masukkan tinggi limas: ");
                    int t = alden.nextInt();
                    System.out.println("Volume limas persegi: " + volumeLimasPersegi(s, t));
                    break;
                }
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia");
            }
        } while (pilihan != 0);
        alden.close();
    }
}