public class BankBNI extends Bank {
    
    // a. Overriding Suku Bunga BNI menjadi 4%
    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BNI adalah : 4%");
    }

    // c. Overriding transferUang agar bank tujuan bernilai "BNI"
    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        if (!bankTujuan.equalsIgnoreCase("BNI")) {
            System.out.println("[Sistem BNI] Mengoreksi nama bank tujuan menjadi BNI.");
            bankTujuan = "BNI";
        }
        super.transferUang(jumlah, rekeningTujuan, bankTujuan);
    }
}