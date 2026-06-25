public class Bank {
    
    // 1) Overload 1: Transfer ke rekening lain (sesama bank)
    public void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("--- Transfer Sesama Bank ---");
        System.out.println("Transfer sebesar Rp" + jumlah + " ke rekening " + rekeningTujuan + " BERHASIL.");
        System.out.println("Biaya Transfer: Rp" + hitungBiayaTransfer(""));
    }

    // 2) Overload 2: Transfer ke rekening lain di bank berbeda
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("--- Transfer Antar Bank ---");
        System.out.println("Transfer sebesar Rp" + jumlah + " ke rekening " + rekeningTujuan + " (" + bankTujuan + ") BERHASIL.");
        System.out.println("Biaya Transfer: Rp" + hitungBiayaTransfer(bankTujuan));
    }

    // 3) Overload 3: Transfer dengan tambahan berita
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan, String berita) {
        System.out.println("--- Transfer Antar Bank dengan Berita ---");
        System.out.println("Transfer sebesar Rp" + jumlah + " ke rekening " + rekeningTujuan + " (" + bankTujuan + ") BERHASIL.");
        System.out.println("Berita: \"" + berita + "\"");
        System.out.println("Biaya Transfer: Rp" + hitungBiayaTransfer(bankTujuan));
    }

    // 4) Menampilkan suku bunga standar
    public void sukuBunga() {
        System.out.println("Suku Bunga standar adalah 3%");
    }

    // Bonus Challenge: Fitur menghitung biaya transfer berdasarkan bank tujuan
    public int hitungBiayaTransfer(String bankTujuan) {
        if (bankTujuan == null || bankTujuan.isEmpty()) {
            return 0; // Sesama bank gratis biaya admin
        } else if (bankTujuan.equalsIgnoreCase("BNI")) {
            return 5000;
        } else if (bankTujuan.equalsIgnoreCase("BCA")) {
            return 6500;
        } else {
            return 7500; // Biaya bank umum lainnya
        }
    }
}