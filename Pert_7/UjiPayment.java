package Pert_7;

public class UjiPayment {
    public static void main(String[] args) {
        EWalletPayment eWallet = new EWalletPayment("OVO", 50000.0, 150000.0);

        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");
        System.out.printf("Saldo awal: %.0f\n", eWallet.getSaldoAwal());
        System.out.printf("Memproses pembayaran sebesar %.0f...\n", eWallet.getNominalPembayaran());
        System.out.printf("(Biaya Transaksi: %.0f)\n", eWallet.getTransactionFee());

        System.out.println("\n" + eWallet.processPayment());

        System.out.printf("Sisa Saldo: %.0f\n", eWallet.getBalance());
        System.out.println(eWallet.getPaymentDetails());
        System.out.println("=========================================");
    }
}
