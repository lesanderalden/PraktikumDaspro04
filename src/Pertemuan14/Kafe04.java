package Pertemuan14;
import java.util.Scanner;
public class Kafe04 {

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
    int persen = 0;

    if (kodePromo.equals("DISKON50")) {
        persen = 50;
    } else if (kodePromo.equals("DISKON30")) {
        persen = 30;
    } else {
        System.out.println("Kode promo invalid");
    }

    if (isMember) {
        persen += 10;
    }

    return (total * persen) / 100;
}

    public static int jumlahMenu() {
        return 6;
    }

    public static void main(String[] args) {
        Scanner alden = new Scanner(System.in);
        Menu("Andi", true);
        int totalBayar = 0;
        while (true) {
            System.out.println("---------------------------------");
            System.out.print("Masukkan nomor menu yang ingin Anda pesan (0 untuk selesai): ");
            int pilihanMenu = alden.nextInt();
            if (pilihanMenu == 0) {
                break;
            }
            if (pilihanMenu < 1 || pilihanMenu > jumlahMenu()) {
                System.out.println("Menu tidak tersedia, silahkan input ulang!");
                continue;
            }
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = alden.nextInt();
            int subtotal = hitungTotalHarga04(pilihanMenu, banyakItem);
            totalBayar += subtotal;
            System.out.println("Subtotal: Rp" + subtotal);
        }
        alden.nextLine();
        System.out.print("Masukkan kode promo: ");
        String kodePromo = alden.nextLine();
        int diskon = hitungDiskon(totalBayar, kodePromo, true);
        System.out.println("=======================================");
        System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);
        System.out.println("Besar diskon: Rp"+diskon);
        System.out.println("=======================================");
        System.out.println("Total yang harus dibayar: Rp" + (totalBayar - diskon));
        alden.close();
    }

    public static int hitungTotalHarga04(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        System.out.println("=======================================");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("============ MENU RESTO KAFE ============");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Jumlah menu: " + jumlahMenu());
        System.out.println("===========================");
        System.out.println("Silahkan pilih menu yang Anda inginkan.");
    }
}
