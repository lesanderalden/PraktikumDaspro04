package Pertemuan13;
import java.util.Scanner;
public class BioskopWithScanner04 {
    public static void main(String[] args) {
        Scanner alden = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];
        do {
            System.out.println("===== MENU BIOSKOP =====");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu (1/2/3): ");
            menu = alden.nextInt();
            alden.nextLine();

            switch (menu) {
                case 1:
                    do {
                        System.out.print("Masukkan nama: ");
                        nama = alden.nextLine();
                        while (true) {
                            System.out.print("Masukkan baris (1-4): ");
                            baris = alden.nextInt();
                            System.out.print("Masukkan kolom (1-2): ");
                            kolom = alden.nextInt();
                            alden.nextLine();
                            if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                            System.out.println("Nomor baris atau kolom tidak tersedia! Silakan masukkan ulang!.");
                            } else if (penonton[baris - 1][kolom - 1] != null) {
                                System.out.println("Kursi sudah terisi oleh penonton lain! Silakan pilih tempat lain!");
                            } else {
                                penonton[baris - 1][kolom - 1] = nama;
                                break;
                            }
                        }
                        System.out.print("Input penonton lainnya? (y/n): ");
                        pilihan = alden.nextLine();
                    } while (pilihan.equalsIgnoreCase("y"));
                    break;
                case 2:
                    System.out.println("\n=== DAFTAR PENONTON ===");
                    for (int i = 0; i < penonton.length; i++) {
                        System.out.print("Baris ke-" + (i + 1) + ": ");
                        for (int j = 0; j < penonton[i].length; j++) {
                            String isiKursi = (penonton[i][j] == null) ? "*****" : penonton[i][j];
                            System.out.print(isiKursi + "\t");
                        }
                        System.out.println();
                    }
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak valid! Silakan pilih 1, 2, atau 3.");
                    break;
            }
        } while (menu != 3);
        alden.close();
    }
}
