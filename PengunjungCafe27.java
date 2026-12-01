public class PengunjungCafe27 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar nama pengungung:");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    static void main(String[] args) {
        daftarPengunjung("adi");
        daftarPengunjung("Ali", "Budi", "Citra");
         String[] tamu = { "Andi", "Budi", "Citra" };
        daftarPengunjung(tamu);
       
    }

}
