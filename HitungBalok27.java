import java.util.Scanner;

public class HitungBalok27 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, LP, vol;
        for (int i = 1; i <= 3; i++) {
            System.out.println("Penghitungan balok ke-" + i);
            System.out.print("Masukkan panjang: ");
            p = input.nextInt();
            System.out.print("Masukkan lebar: ");
            l = input.nextInt();
            System.out.print("Masukkan tinggi: ");
            t = input.nextInt();
            L = hitungLuas(p, l);
            LP = hitungLuasPermukaanBalok(p, l, t);
            vol = hitungVolume(p, l, t);

            System.out.println("Luas alas: " + L);
            System.out.println("Luas permukaan: " + LP);
            System.out.println("Volume: " + vol);
        }
        input.close();
    }

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    static int hitungVolume(int p, int l, int t) {
        int volume = hitungLuas(p, l) * t;
        return volume;
    }

    static int kurang(int a, int b) {
        return a - b;
    }

}