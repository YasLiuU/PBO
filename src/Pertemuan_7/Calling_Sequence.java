public class Calling_Sequence {

    static void tampilkanMenu() {
        System.out.println("=== SISTEM PERPUSTAKAAN ===");
        tampilkanBuku();
    }

    static void tampilkanBuku() {
        System.out.println("Judul Buku: Pemrograman Java");
        System.out.println("Penulis: Budi");
        hitungBuku();
    }

    static void hitungBuku() {
        System.out.println("Jumlah Buku: 10");
    }

    public static void main(String[] args) {
        tampilkanMenu();
        System.out.println("Program selesai.");
    }
}