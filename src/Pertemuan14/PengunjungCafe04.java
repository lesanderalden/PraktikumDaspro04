package Pertemuan14;

public class PengunjungCafe04 {
    public static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int x : harga) {
            total += x;
        }
        return total;
    }

    public static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Daftar nama pengunjung di meja " +nomorMeja+": ");
        for (String x : namaPengunjung) {
            System.out.println("- "+x);
        }
    }

    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(7, tamu);

        System.out.println("Total 1 argumen: Rp" + hitungTotalBelanja(15000));
        System.out.println("Total 3 argumen: Rp" + hitungTotalBelanja(15000, 20000, 22000));
        System.out.println("Total 5 argumen: Rp" + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    }
}
