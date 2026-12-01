import java.util.Scanner;

public class HitungBalok27 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Masukkan panjang: ");
        p = input.nextInt();
        System.out.print("Masukkan lebar balok: ");
        l = input.nextInt();
        System.out.print("Masukkan tinggi balok: ");
        t = input.nextInt();

        L = p * l;
        System.out.println("Luas balok adalah: " + L);

        vol = p * l * t;
        System.out.println("Volume balok adalah: " + vol);

        input.close();
    }

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
}