public class PengunjungCafe27 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja);
        System.out.println("Daftar nama pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung(5, "Ali", "Budi", "Citra");
        int total1 = hitungTotalBelanja(30000);
        int total2 = hitungTotalBelanja(12000, 26700, 22400);
        int total3 = hitungTotalBelanja(12000, 12200, 18300, 24000, 2400);

        System.out.println("Total belanja pengunjung 1: " + total1);
        System.out.println("Total belanja pengunjung 2: " + total2);
        System.out.println("Total belanja pengunjung 3: " + total3);
    }
}