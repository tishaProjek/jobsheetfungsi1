import java.util.Scanner;

public class kafe27 {

    public static int jumlahMenu() {
        return 6;
    }

    public static void menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }
        System.out.println("---menurestoran kafe---");
        System.out.println("1. kopi hitam 15k");
        System.out.println("2. cappuccino 20k");
        System.out.println("3. latte 22k");
        System.out.println("4. teh tarik 12k");
        System.out.println("5. roti bakar 10k");
        System.out.println("6. mie goreng  18k");
        System.out.println("------------------");
        System.out.println("silahkan pilih menu yang anda inginkan");

    }

    public static int hitungTotalHarga27(int pilihanMenu, int banyakItem) {
        int[] hargaItems = { 15000, 20000, 22000, 12000, 10000, 18000 };

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;

    }
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        double diskon = 0;
        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            diskon = total * 50 / 100;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            diskon = total * 30 / 100;
        } else {
            System.out.println("Kode promo tidak valid");
        }

        if (isMember) {
            diskon = diskon + (total * 10 / 100);
        }

        return (int) diskon;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean member = false; 
        menu("udin", false, 15);
        int totalKeseluruhan = 0;
        String lagi;

        do {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu >= 1 && pilihanMenu <= jumlahMenu()) {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                int banyakItem = sc.nextInt();
                totalKeseluruhan += hitungTotalHarga27(pilihanMenu, banyakItem);
            } else {
                System.out.println("Menu tidak tersedia");
            }

            System.out.print("Pesan menu lain? (y/n): ");
            lagi = sc.next();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.print("Masukkan kode promo (jika ada): ");
        String kodePromo = sc.next();
        int totalDiskon = hitungDiskon(totalKeseluruhan, kodePromo, member);
        int totalBayar = totalKeseluruhan - totalDiskon;

        System.out.println("Total sebelum diskon: Rp" + totalKeseluruhan);
        System.out.println("Total diskon: Rp" + totalDiskon);
        System.out.println("Total yang harus dibayar: Rp" + totalBayar);

    }

    
}
