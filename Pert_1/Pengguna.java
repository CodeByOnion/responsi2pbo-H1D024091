package Pert_1;

public class Pengguna {
    // State (variabel) yang diperlukan
    public int umur;
    public double beratBadan;
    public double tinggiBadan;

    // Konstanta faktorAktivitas (final & static)
    public static final double FAKTOR_AKTIVITAS = 1.2;

    // Constructor
    public Pengguna(int umur, double beratBadan, double tinggiBadan) {
        this.umur = umur;
        this.beratBadan = beratBadan;
        this.tinggiBadan = tinggiBadan;
    }

    public double hitungBMI() {
        double tinggiMeter = this.tinggiBadan / 100.0;
        return this.beratBadan / (tinggiMeter * tinggiMeter);
    }

    public void tampilKategori() {
        double bmi = hitungBMI();
        String kategori;
        if (bmi < 18.5) {
            kategori = "Kurus";
        } else if (bmi < 25.0) {
            kategori = "Normal";
        } else {
            kategori = "Obesitas";
        }
        System.out.println("Kategori: " + kategori);
    }

    public double hitungKalori() {
        return this.beratBadan * FAKTOR_AKTIVITAS * 10.0;
    }

    public void tampilInfo() {
        System.out.println("Umur: " + this.umur + " tahun");
        System.out.println("Berat: " + this.beratBadan + " kg");
        System.out.println("Tinggi: " + this.tinggiBadan + " cm");

        System.out.printf("BMI: %.2f\n", hitungBMI());
        tampilKategori();
        System.out.printf("Kebutuhan Kalori: %.0f kal/hari\n", hitungKalori());
    }
}
