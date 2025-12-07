package Pert_2;

public class BarangMusik {
    private String kodeBarang;
    private String namaAlatMusik;
    private double hargaSatuan;
    private int jumlahStok;

    // Cara ketiga: Constructor Data Lengkap
    public BarangMusik(String kode, String nama, double harga, int stok) {
        this.kodeBarang = kode;
        this.namaAlatMusik = nama;
        this.hargaSatuan = harga;
        this.jumlahStok = stok;
    }

    // Cara kedua: Constructor Kode, Nama, dan Harga (Stok 0)
    public BarangMusik(String kode, String nama, double harga) {
        this(kode, nama, harga, 0);
    }

    // Cara pertama: Constructor Hanya Kode dan Nama (Harga 0, Stok 0)
    public BarangMusik(String kode, String nama) {
        this(kode, nama, 0.0);
    }

    public void ubahHarga(double hargaBaru) {
        if (hargaBaru >= 0) {
            this.hargaSatuan = hargaBaru;
        }
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            this.jumlahStok += jumlah;
        }
    }

    public void tampilInfo() {
        System.out.println(
                "Alat musik " + this.namaAlatMusik +
                        " | Kode: " + this.kodeBarang +
                        " | Harga: Rp " + this.hargaSatuan +
                        " | Stok: " + this.jumlahStok + " unit"
        );
    }
}
