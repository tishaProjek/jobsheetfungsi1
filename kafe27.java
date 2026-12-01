import java.util.Scanner;

public class kafe27 {

    public static int jumlahMenu() {
        return 6;
    }

    public static void menu(String namaPelanggan, boolean isMember, int jamKunjung) {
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

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Masukkan nama pelanggan: ");
        String namaPelanggan = sc.nextLine();

        System.out.print("Apakah member? (y/n): ");
        String jawab = sc.next();
        boolean isMember = jawab.equalsIgnoreCase("y");

        System.out.print("Masukkan jam kunjungan : ");
        int jamKunjung = sc.nextInt();

        menu(namaPelanggan, isMember, jamKunjung);
        
        int total = jumlahMenu();
        System.out.println("total menu yang tersedia: " + total);
    }
}
