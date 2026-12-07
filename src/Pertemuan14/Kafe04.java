package Pertemuan14;
import java.util.Scanner;
public class Kafe04 {
    
    public static int jumlahMenu() {
        return 6;
    }

    public static void main(String[] args) {
        Scanner alden = new Scanner(System.in);
        String nama;
        int lamaKunjung;
        boolean isMember;

        System.out.println("============ DATA PELANGGAN ============");
        System.out.print("Masukkan nama pelanggan: ");
        nama = alden.nextLine();
        System.out.print("Status member (true/false): ");
        isMember = alden.nextBoolean();
        System.out.print("Lama berkunjung: ");
        lamaKunjung = alden.nextInt();
        Menu(nama, isMember, lamaKunjung);
        alden.close();
    }

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, "+namaPelanggan+"!");

        System.out.println("========================================");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("============ MENU RESTO KAFE ============");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Jumlah menu: "+jumlahMenu());
        System.out.println("===========================");
        System.out.println("Silahkan pilih menu yang Anda inginkan.");
    }
}
