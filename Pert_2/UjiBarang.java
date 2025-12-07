package Pert_2;

public class UjiBarang {
    public static void main(String[] args) {
        // 1. Barang Pertama: Gitar Akustik
        BarangMusik gitarAkustik = new BarangMusik("GTR-001", "Gitar Akustik Yamaha");
        gitarAkustik.ubahHarga(1500000.0);
        gitarAkustik.tambahStok(5);

        // 2. Barang Kedua: Drum Set
        BarangMusik drumSet = new BarangMusik("DRM-001", "Drum Set Pearl", 8500000.0, 3);

        System.out.println("=== INVENTARIS TOKO NADAKITA ===");
        gitarAkustik.tampilInfo();
        drumSet.tampilInfo();
    }
}
