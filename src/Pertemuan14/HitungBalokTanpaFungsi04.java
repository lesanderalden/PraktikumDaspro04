package Pertemuan14;
import java.util.Scanner;
public class HitungBalokTanpaFungsi04 {
    public static void main(String[] args) {
        Scanner alden = new Scanner(System.in);
        int p, l, t, L, vol;
        System.out.print("Masukkan panjang: ");
        p = alden.nextInt();
        System.out.print("Masukkan lebar: ");
        l = alden.nextInt();
        System.out.print("Masukkan tinggi: ");
        t = alden.nextInt();

        L = p * l;
        System.out.println("Luas persegi panjang adalah "+L);

        vol = p * l * t;
        System.out.println("Volume balok adalah "+vol);
        alden.close();
    }
}
