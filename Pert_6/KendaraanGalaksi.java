public abstract class KendaraanGalaksi {
    private String namaKendaraan;
    protected int levelEnergi;
    private int kapasitasPenumpang;

    public KendaraanGalaksi(String namaKendaraan, int kapasitasPenumpang) {
        this.namaKendaraan = namaKendaraan;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.levelEnergi = 100;
    }

    public final void tampilStatus() {
        System.out.println(this.namaKendaraan + " | Energi: " + this.levelEnergi + "%" + " | Kapasitas: " + this.kapasitasPenumpang + " orang");
    }

    // Abstract methods
    public abstract void aktifkanMesin();
    public abstract void jelajah(int jarak);
    public abstract void isiEnergi(int jumlah);
}