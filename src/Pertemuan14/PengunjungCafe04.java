package Pertemuan14;

public class PengunjungCafe04 {
    public static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Daftar nama pengunjung di meja " +nomorMeja+": ");
        for (String x : namaPengunjung) {
            System.out.println("- "+x);
        }
    }

    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(7, tamu);
    }
}
