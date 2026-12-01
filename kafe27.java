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
    public static int hitungTotalHarga27 (int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        
        int hargaTotal = hargaItems[pilihanMenu - 1 ] * banyakItem;
        return hargaTotal;
        
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.print("masukkan nomor menu yang ingin anda pesan: ");
        int pilihanMenu = sc.nextInt();
        System.out.print("masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = sc.nextInt();
        
        int totalBayar = hitungTotalHarga27(pilihanMenu, banyakItem);
        System.out.println("total harga untuk pesanan anda: Rp: " + totalBayar);

    }
}
