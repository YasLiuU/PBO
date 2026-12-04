import java.util.Scanner;

public class SistemPerpustakaan {

    // STATIC OBJECT: Scanner digunakan untuk menerima input pengguna
    static Scanner input = new Scanner(System.in);

    // STATIC VARIABLE: menyimpan jumlah buku dipinjam dan transaksi
    static int jumlahDipinjam = 0;
    static int transaksi = 0;

    // METHOD: membaca input angka dan melakukan validasi
    static int angka(String pesan) {
        while (true) {
            try {
                System.out.print(pesan);
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang benar!");
            }
        }
    }

    // METHOD: menampilkan informasi buku
    // PARAMETER: Buku b menerima objek buku
    static void tampilkan(Buku b) {
        System.out.println("\nJenis: " + b.getJenis());
        System.out.println("Judul: " + b.getJudul());
        System.out.println("Penulis: " + b.getPenulis());
        System.out.println("Tahun: " + b.getTahun());
        System.out.println("Stok: " + b.getStok());
    }

    // METHOD: menjalankan proses berdasarkan pilihan menu
    // SWITCH CASE: menentukan perintah yang dijalankan
    static void proses(Buku b, int pilih) {
        switch (pilih) {

            case 1:
                // Memanggil method untuk menampilkan buku
                tampilkan(b);
                break;

            case 2:
                // Meminjam buku jika stok masih tersedia
                if (b.getStok() > 0) {
                    b.setStok(b.getStok() - 1);
                    jumlahDipinjam++;
                    transaksi++;
                    System.out.println("Buku berhasil dipinjam.");
                } else {
                    System.out.println("Stok buku habis.");
                }
                break;

            case 3:
                // Menambahkan jumlah stok buku
                b.setStok(b.getStok() + angka("Jumlah tambahan: "));
                transaksi++;
                System.out.println("Stok berhasil ditambahkan.");
                break;

            case 4:
                // Mengubah data buku menggunakan setter
                System.out.print("Judul baru: ");
                b.setJudul(input.nextLine());

                System.out.print("Penulis baru: ");
                b.setPenulis(input.nextLine());

                b.setTahun(angka("Tahun terbit baru: "));
                transaksi++;
                System.out.println("Data berhasil diubah.");
                break;

            case 5:
                // Mengembalikan buku dan menambah stok
                if (jumlahDipinjam > 0) {
                    b.setStok(b.getStok() + 1);
                    jumlahDipinjam--;
                    transaksi++;
                    System.out.println("Buku berhasil dikembalikan.");
                } else {
                    System.out.println("Belum ada buku yang dipinjam.");
                }
                break;

            case 6:
                // Mengakhiri program
                System.out.println("Program selesai.");
                break;

            default:
                // Validasi jika pilihan menu tidak tersedia
                System.out.println("Pilihan tidak tersedia.");
        }
    }

    // MAIN METHOD: titik awal program dijalankan
    public static void main(String[] args) {

        System.out.println("=== PILIH JENIS BUKU ===");
        System.out.println("1. Fiksi");
        System.out.println("2. Nonfiksi");

        int jenis = angka("Pilihan: ");

        // OBJECT: variabel buku dapat menampung objek subclass
        Buku buku;

        // POLYMORPHISM: superclass digunakan untuk menunjuk objek subclass
        if (jenis == 1) {
            buku = new BukuFiksi("Laskar Pelangi", "Iyas", 2005, 5);
        } else {
            buku = new BukuNonFiksi("Atomic Habits", "James Clear", 2018, 5);
        }

        int pilih;

        // DO-WHILE: menu terus ditampilkan sampai pengguna memilih keluar
        do {
            System.out.println("\n=== MENU PERPUSTAKAAN ===");
            System.out.println("1. Tampilkan Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Tambah Stok");
            System.out.println("4. Ubah Data Buku");
            System.out.println("5. Kembalikan Buku");
            System.out.println("6. Keluar");

            pilih = angka("Pilih menu: ");

            // Memanggil method proses sesuai pilihan pengguna
            proses(buku, pilih);

        } while (pilih != 6);

        // Menampilkan jumlah transaksi dan buku yang masih dipinjam
        System.out.println("Total transaksi: " + transaksi);
        System.out.println("Buku sedang dipinjam: " + jumlahDipinjam);
    }
}
