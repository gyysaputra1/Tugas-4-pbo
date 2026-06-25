public class BankBCA extends Bank {
    
    // b. Overriding Suku Bunga BCA menjadi 4.5%
    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BCA adalah : 4.5%");
    }

    // c. Overriding transferUang agar bank tujuan bernilai "BCA"
    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        if (!bankTujuan.equalsIgnoreCase("BCA")) {
            System.out.println("[Sistem BCA] Mengoreksi nama bank tujuan menjadi BCA.");
            bankTujuan = "BCA";
        }
        super.transferUang(jumlah, rekeningTujuan, bankTujuan);
    }
}