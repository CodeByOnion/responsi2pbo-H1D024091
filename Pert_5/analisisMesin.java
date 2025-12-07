package Pert_5;

public class analisisMesin {
    public static void main(String[] args) {

        // 1. Buat array defaultMesin
        defaultMesin[] inventarisMesin = new defaultMesin[5];

        // 2. Isi array sesuai Data Uji Coba BARU
        // 1. Honda Supra X (125 HP)
        inventarisMesin[0] = new mesinMotor("Honda Supra X", 125, "Bebek");

        // 2. Kubota MX5200 (520 HP, Tarik 5.0)
        inventarisMesin[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);

        // 3. EcoTrac Z900 (300 HP, Tarik 4.2, Baterai 70)
        inventarisMesin[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);

        // 4. Yamaha R25 (250 HP)
        inventarisMesin[3] = new mesinMotor("Yamaha R25", 250, "Sport");

        // 5. Volta FarmX (200 HP, Tarik 3.5, Baterai 80) -> HP diupdate jadi 200
        inventarisMesin[4] = new mesinTraktorListrik("Volta FarmX", 200, 3.5, 80);


        // --- Output Bagian 1: Tampil Info & Performa ---
        System.out.println("=== DATA MESIN MEGATECH ===");

        for (int i = 0; i < inventarisMesin.length; i++) {
            defaultMesin mesin = inventarisMesin[i];
            mesin.tampilInfo();
            System.out.println("Kategori: " + mesin.kategoriMesin());
            System.out.printf("Performa: %.1f\n\n", mesin.nilaiPerforma());
        }

        // --- Output Bagian 2: Suara Mesin ---
        System.out.println("=== SUARA MESIN ===");
        for (int i = 0; i < inventarisMesin.length; i++) {
            defaultMesin mesin = inventarisMesin[i];

            // Cek TraktorListrik DULUAN karena ia juga turunan Traktor
            if (mesin instanceof mesinTraktorListrik) {
                mesinTraktorListrik m = (mesinTraktorListrik) mesin;
                System.out.println(m.suaraMesin());
            } else if (mesin instanceof mesinMotor) {
                mesinMotor m = (mesinMotor) mesin;
                System.out.println(m.suaraMesin());
            } else if (mesin instanceof mesinTraktor) {
                mesinTraktor m = (mesinTraktor) mesin;
                System.out.println(m.suaraMesin());
            }
        }

        // --- Output Bagian 3: Mesin Performa Tertinggi ---
        defaultMesin mesinTertinggi = null;
        double performaTertinggi = -1.0;

        for (int i = 0; i < inventarisMesin.length; i++) {
            double performaSaatIni = inventarisMesin[i].nilaiPerforma();
            if (performaSaatIni > performaTertinggi) {
                performaTertinggi = performaSaatIni;
                mesinTertinggi = inventarisMesin[i];
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");
        if (mesinTertinggi != null) {
            System.out.printf("%s -> %.1f\n", mesinTertinggi.namaMesin, performaTertinggi);
        }

        // --- Output Bagian 4: TOP 3 Mesin Terbaik (Manual Sort) ---
        // Bubble Sort Descending (Tanpa Import)
        for (int i = 0; i < inventarisMesin.length - 1; i++) {
            for (int j = 0; j < inventarisMesin.length - 1 - i; j++) {
                if (inventarisMesin[j].nilaiPerforma() < inventarisMesin[j + 1].nilaiPerforma()) {
                    defaultMesin temp = inventarisMesin[j];
                    inventarisMesin[j] = inventarisMesin[j + 1];
                    inventarisMesin[j + 1] = temp;
                }
            }
        }

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");
        int limit = 3;
        if (inventarisMesin.length < 3) limit = inventarisMesin.length;

        for (int i = 0; i < limit; i++) {
            defaultMesin mesin = inventarisMesin[i];
            System.out.printf("%d. %s -> %.1f\n", (i + 1), mesin.namaMesin, mesin.nilaiPerforma());
        }
    }
}
