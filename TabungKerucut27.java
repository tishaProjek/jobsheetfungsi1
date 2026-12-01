import java.util.Scanner;

public class TabungKerucut27 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;
        double r, t, hasil;

        do {
            System.out.println("menu Perhitungan Tabung dan Kerucut");
            System.out.println("1. luas Lingkaran");
            System.out.println("2. volume Tabung");
            System.out.println("3. luas Permukaan Tabung");
            System.out.println("4. volume Kerucut");
            System.out.println("0. keluar");
            System.out.print("pilih menu: ");
            pilihan = input.nextInt();

            if (pilihan == 1) {
                System.out.print("masukkan jari jari: ");
                r = input.nextDouble();

                hasil = luasLingkaran(r);
                System.out.println("luas lingkaran: " + hasil);

            } else if (pilihan == 2) {
                System.out.print("masukkan jari jari: ");
                r = input.nextDouble();

                System.out.print("masukkan tinggi: ");
                t = input.nextDouble();

                hasil = volumeTabung(r, t);
                System.out.println("Volume tabung: " + hasil);

            } else if (pilihan == 3) {
                System.out.print("masukkan jari jari: ");
                r = input.nextDouble();

                System.out.print("masukkan tinggi: ");
                t = input.nextDouble();

                hasil = luasPermukaanTabung(r, t);
                System.out.println("luas permukaan tabung: " + hasil);

            } else if (pilihan == 4) {
                System.out.print("masukkan jari jari: ");
                r = input.nextDouble();

                System.out.print("masukkan tinggi: ");
                t = input.nextDouble();

                hasil = volumeKerucut(r, t);
                System.out.println("Volume kerucut: " + hasil);

            } else if (pilihan == 0) {
                System.out.println("program selesai.");

            } else {
                System.out.println("pilihan tidak tersedia.");
            }

        } while (pilihan != 0);

        input.close();
    }

    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }
    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * luasLingkaran(r) + (2 * Math.PI * r * t);
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }
}