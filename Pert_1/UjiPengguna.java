package Pert_1;

public class UjiPengguna {
    public static void main(String[] args) {
        // Data Uji Coba: Umur: 25 tahun, Berat: 60 kg, Tinggi: 170 cm
        Pengguna penggunaUji = new Pengguna(25, 60.0, 170.0);

        System.out.println("=== Informasi Kesehatan Pengguna ===");
        penggunaUji.tampilInfo();
        System.out.println("====================================");

        // --- Demonstrasi Konstanta Final ---
        System.out.println("\n--- Demonstrasi Konstanta Final ---");
        System.out.println("Nilai faktor aktivitas: " + Pengguna.FAKTOR_AKTIVITAS);
        System.out.println("Faktor aktivitas bersifat final (konstan)");

        // penggunaUji.FAKTOR_AKTIVITAS = 1.5; // Error jika dijalankan
    }
}
