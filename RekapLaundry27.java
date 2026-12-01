import java.util.Scanner;

public class RekapLaundry27 {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int n, m;

        System.out.print("jumlah layanan: ");
        n = input.nextInt();

        System.out.print("jumlah hari: ");
        m = input.nextInt();

        String[] layanan = new String[n];
        int[] harga = new int[n];
        int[][] data = new int[n][m];
        for (int i = 0; i < n; i++) {
            System.out.print("nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = input.next();

            System.out.print("harga per kg: ");
            harga[i] = input.nextInt();
        }

        inputData(data);
        tampilData(data, layanan, harga);

        System.out.println("total berat");
        for (int i = 0; i < n; i++) {
            System.out.println(layanan[i] + " : "
                    + totalPerLayanan(data, i) + " kg");
        }
        tampilLayananTerbesar(data, layanan);

        int hari = hariTersibuk(data);
        System.out.println("hari tersibuk: Hari ke-" + (hari + 1));

        tampilPendapatan(data, layanan, harga);
        input.close();
    }

    static void inputData(int[][] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\n" + "layanan ke-" + (i + 1));

            for (int j = 0; j < data[i].length; j++) {
                System.out.print("hari ke-" + (j + 1) + ": ");
                data[i][j] = input.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] layanan, int[] harga) {
        System.out.println("rekap laundry");

        System.out.print("layanan\tHarga\t");

        for (int j = 0; j < data[0].length; j++) {
            System.out.print("Hari-" + (j + 1) + "\t");
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.print(layanan[i] + "\t" + harga[i] + "\t");

            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + "\t");
            }
        System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
 return total;
    }

    static void tampilLayananTerbesar(int[][] data, String[] layanan) {
        int terbesar = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, terbesar)) {
                terbesar = i;
            }}

        System.out.println("layanan terberat: " + layanan[terbesar]);
        System.out.println("total: " + totalPerLayanan(data, terbesar) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int terbesar = 0;
        int indeksHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int total = 0;

            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }

            if (total > terbesar) {
                terbesar = total;
                indeksHari = j;
            }}

        return indeksHari;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatan = 0;

        System.out.println("pendapatan");

        for (int i = 0; i < layanan.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];

            System.out.println(layanan[i] + " : Rp" + pendapatan);

            totalPendapatan += pendapatan; }

        System.out.println("total pendapatan: Rp" + totalPendapatan);
    }
}