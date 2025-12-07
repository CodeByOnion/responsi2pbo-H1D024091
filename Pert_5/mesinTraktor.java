package Pert_5;

public class mesinTraktor extends defaultMesin {
    protected double kapasitasTarik;

    public mesinTraktor(String nama, int hp, double tarik) {
        super(nama, hp);
        this.kapasitasTarik = tarik;
    }

    @Override
    public void tampilInfo() {
        // Format: Mesin Traktor [Nama] | Tarik: [Tarik] ton | Tenaga: [HP] HP
        System.out.printf("Mesin Traktor %s | Tarik: %.1f ton | Tenaga: %d HP\n",
                this.namaMesin, this.kapasitasTarik, this.tenagaHP);
    }

    @Override
    public double nilaiPerforma() {
        // Rumus BARU: (tenagaHP x 0.9) + (kapasitasTarik x 10)
        return (this.tenagaHP * 0.9) + (this.kapasitasTarik * 10.0);
    }

    @Override
    public String kategoriMesin() {
        return "Mesin Traktor";
    }

    public String suaraMesin() {
        return "GGGRRRR! Hidup mesinnn!";
    }
}
