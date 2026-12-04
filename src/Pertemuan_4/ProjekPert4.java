import java.util.Scanner;

// CLASS: menyimpan data buku
class Buku {
    String judul, penulis;
    int tahun, stok;

    Buku(String judul, String penulis, int tahun, int stok) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahun = tahun;
        this.stok = stok;
    }
}

public class ProjekPert4 {

    static Scanner input = new Scanner(System.in);
    static int jumlahDipinjam = 0;
    static int transaksi = 0;

    // FUNCTION RETURNING VALUE: membaca input angka
    static int inputAngka(String pesan) {
        while (true) {
            try {
                System.out.print(pesan);
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang benar!");
            }
        }
    }

    // FUNCTION VOID: menampilkan data buku
    // PARAMETER: menerima objek Buku
    static void tampilkanBuku(Buku buku) {
        System.out.println("\n=== DATA BUKU ===");
        System.out.println("Judul: " + buku.judul);
        System.out.println("Penulis: " + buku.penulis);
        System.out.println("Tahun: " + buku.tahun);
        System.out.println("Stok: " + buku.stok);
    }

    // VALUE PARAMETER: menerima salinan nilai angka
    // RETURNING VALUE: mengembalikan hasil penjumlahan
    static int hitungStok(int stok, int tambahan) {
        return stok + tambahan;
    }

    // REFERENCE OBJEK: menerima objek Buku
    // VOID: menjalankan proses peminjaman
    static void pinjamBuku(Buku buku) {
        if (buku.stok > 0) {
            buku.stok--;
            jumlahDipinjam++;
            transaksi++;
            System.out.println("Buku berhasil dipinjam.");
        } else {
            System.out.println("Stok buku habis.");
        }
    }

    // FUNCTION VOID: menambahkan stok buku
    static void tambahStok(Buku buku) {
        int tambahan = inputAngka("Jumlah tambahan: ");

        if (tambahan > 0) {
            buku.stok = hitungStok(buku.stok, tambahan);
            transaksi++;
            System.out.println("Stok berhasil ditambahkan.");
        } else {
            System.out.println("Jumlah harus lebih dari 0!");
        }
    }

    // FUNCTION VOID: mengembalikan buku
    static void kembalikanBuku(Buku buku) {
        if (jumlahDipinjam > 0) {
            buku.stok++;
            jumlahDipinjam--;
            transaksi++;
            System.out.println("Buku berhasil dikembalikan.");
        } else {
            System.out.println("Belum ada buku yang dipinjam.");
        }
    }

    // FUNCTION VOID: mengubah data buku
    static void ubahData(Buku buku) {
        System.out.print("Judul baru: ");
        buku.judul = input.nextLine();

        System.out.print("Penulis baru: ");
        buku.penulis = input.nextLine();

        buku.tahun = inputAngka("Tahun terbit baru: ");
        transaksi++;

        System.out.println("Data berhasil diubah.");
    }

    // FUNCTION: memproses pilihan menu
    static void prosesMenu(Buku buku, int pilihan) {
        switch (pilihan) {
            case 1:
                tampilkanBuku(buku);
                break;
            case 2:
                pinjamBuku(buku);
                break;
            case 3:
                tambahStok(buku);
                break;
            case 4:
                ubahData(buku);
                break;
            case 5:
                kembalikanBuku(buku);
                break;
            case 6:
                System.out.println("Program selesai.");
                break;
            default:
                System.out.println("Pilihan tidak tersedia.");
        }
    }

    // MAIN METHOD: titik awal program
    public static void main(String[] args) {

        // Membuat objek buku
        Buku buku = new Buku("Laskar Pelangi", "Iyas", 2005, 5);

        int pilihan;

        do {
            System.out.println("\n=== MENU PERPUSTAKAAN ===");
            System.out.println("1. Tampilkan Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Tambah Stok");
            System.out.println("4. Ubah Data Buku");
            System.out.println("5. Kembalikan Buku");
            System.out.println("6. Keluar");

            pilihan = inputAngka("Pilih menu: ");

            // Memanggil function dengan parameter
            prosesMenu(buku, pilihan);

        } while (pilihan != 6);

        System.out.println("\nTotal transaksi: " + transaksi);
        System.out.println("Buku sedang dipinjam: " + jumlahDipinjam);
    }
}
