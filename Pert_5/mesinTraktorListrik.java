package Pert_5;

public class mesinTraktorListrik extends mesinTraktor {
    protected double kapasitasBaterai;

    public mesinTraktorListrik(String nama, int hp, double tarik, double baterai) {
        super(nama, hp, tarik);
        this.kapasitasBaterai = baterai;
    }

    @Override
    public void tampilInfo() {
        // Format: Mesin Traktor Listrik [Nama] | Tarik: [Tarik] ton | Baterai: [Bat] kWh | Tenaga: [HP] HP
        System.out.printf("Mesin Traktor Listrik %s | Tarik: %.1f ton | Baterai: %.1f kWh | Tenaga: %d HP\n",
                this.namaMesin, this.kapasitasTarik, this.kapasitasBaterai, this.tenagaHP);
    }

    @Override
    public double nilaiPerforma() {
        // Rumus BARU: (tenagaHP x 1.1) + (kapasitasBaterai x 5)
        // Perhatikan: Traktor Listrik mengabaikan kapasitasTarik dalam rumus performanya di soal baru
        return (this.tenagaHP * 1.1) + (this.kapasitasBaterai * 5.0);
    }

    @Override
    public String kategoriMesin() {
        return "Mesin Traktor Listrik";
    }

    @Override
    public String suaraMesin() {
        return "Bzzzzz! Mesin traktor listrik aktif!";
    }
}
