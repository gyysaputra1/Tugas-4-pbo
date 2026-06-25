public class Main {
    public static void main(String[] args) {
        
        // ==========================================
        // PENGUJIAN KELAS UTAMA & METHOD OVERLOADING
        // ==========================================
        System.out.println("=== PENGUJIAN KELAS BANK (OVERLOADING) ===");
        Bank bankUmum = new Bank();
        
        // Variasi 1: Sesama Bank
        bankUmum.transferUang(500000, "1234567890");
        System.out.println();

        // Variasi 2: Antar Bank
        bankUmum.transferUang(1000000, "9876543210", "Mandiri");
        System.out.println();

        // Variasi 3: Antar Bank dengan Berita
        bankUmum.transferUang(250000, "555666777", "BRI", "Bayar Patungan Makan");
        System.out.println();

        // Variasi 4: Cek Suku Bunga Standar
        bankUmum.sukuBunga();
        System.out.println("\n--------------------------------------------------\n");


        // ==========================================
        // PENGUJIAN KELAS TURUNAN & METHOD OVERRIDING
        // ==========================================
        System.out.println("=== PENGUJIAN KELAS TURUNAN (OVERRIDING) ===");
        
        // Pengujian Bank BNI
        System.out.println("[BANK BNI]");
        BankBNI bni = new BankBNI();
        bni.sukuBunga(); // Menguji output suku bunga BNI (4%)
        // Menguji overriding transfer (akan otomatis memaksa bankTujuan bernilai "BNI")
        bni.transferUang(750000, "111222333", "BCA"); 
        System.out.println();

        // Pengujian Bank BCA
        System.out.println("[BANK BCA]");
        BankBCA bca = new BankBCA();
        bca.sukuBunga(); // Menguji output suku bunga BCA (4.5%)
        // Menguji overriding transfer (akan otomatis memaksa bankTujuan bernilai "BCA")
        bca.transferUang(300000, "444555666", "Mandiri");
        System.out.println();
    }
}

/**
 * Nama : Egi saputra
 * NIM  : 20240040188
 * Tugas: Praktikum Pemrograman Berorientasi Objek (OOP)
 */