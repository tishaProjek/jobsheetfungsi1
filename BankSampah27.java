import java.util.Scanner;

public class BankSampah27 {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int n;
        double[] setoran;
        double total, saldo;
        int terbesar;

        System.out.print("masukkan jumlah nasabah: ");
        n = input.nextInt();
        setoran = inputSetoran(n);
        tampilSetoran(setoran);

       
        total = totalSetoran(setoran);
        System.out.println("total setoran: " + total + " kg");

        System.out.println("saldo nasabah");
        for (int i = 0; i < setoran.length; i++) {
            saldo = hitungSaldo(setoran[i], 3000);
            System.out.println("nasabah " + (i + 1) + 
                    " : Rp" + saldo);
        }

        terbesar = nasabahTerbanyak(setoran);
        System.out.println("setoran terbesar dimiliki Nasabah " 
                + (terbesar + 1));
        System.out.println("berat setoran: " + setoran[terbesar] + " kg");

        input.close();
    }

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("masukkan setoran nasabah " 
                    + (i + 1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }

        return setoran;
    }
    

    static void tampilSetoran(double[] setoran) {
        System.out.println("data setoran");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("nasabah " + (i + 1) 
                    + " : " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;

        for (int i = 0; i < setoran.length; i++) {
            total = total + setoran[i];
        }

        return total;
    }

    static double hitungSaldo(double berat, double harga) {
        return berat * harga;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeksTerbesar = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksTerbesar]) {
                indeksTerbesar = i;
            }
        }

        return indeksTerbesar;
    }
}