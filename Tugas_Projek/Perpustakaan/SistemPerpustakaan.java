
package Tugas_Projek.Perpustakaan;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class SistemPerpustakaan {

    // OBJECT: Scanner untuk menerima input pengguna
    static Scanner input = new Scanner(System.in);

    // ARRAYLIST: menyimpan banyak objek buku
    static ArrayList<Buku> daftarBuku = new ArrayList<>();

    // ARRAYLIST: menyimpan jumlah buku yang dipinjam
    static ArrayList<Integer> jumlahDipinjam = new ArrayList<>();

    // STATIC VARIABLE: menghitung transaksi
    static int transaksi = 0;

    // METHOD: validasi input angka
    static int angka(String pesan) {
        while (true) {
            try {
                System.out.print(pesan);
                int nilai = input.nextInt();
                input.nextLine();
                return nilai;

            } catch (InputMismatchException e) {
                System.out.println("Masukkan angka yang benar!");
                input.nextLine();
            }
        }
    }

    // METHOD: validasi tahun dengan throws
    static void validasiTahun(int tahun) throws IllegalArgumentException {
        if (tahun <= 0) {
            throw new IllegalArgumentException("Tahun terbit tidak valid.");
        }
    }

    // METHOD: validasi stok dengan throws
    static void validasiStok(int stok) throws IllegalArgumentException {
        if (stok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif.");
        }
    }

    // METHOD: menambahkan buku baru
    static void tambahBuku() {
        System.out.println("\n=== TAMBAH BUKU ===");

        try {
            System.out.println("1. Buku Fiksi");
            System.out.println("2. Buku Nonfiksi");

            int jenis = angka("Pilih jenis buku: ");

            if (jenis != 1 && jenis != 2) {
                throw new IllegalArgumentException("Jenis buku tidak tersedia.");
            }

            System.out.print("Judul buku: ");
            String judul = input.nextLine();

            System.out.print("Nama penulis: ");
            String penulis = input.nextLine();

            int tahun = angka("Tahun terbit: ");
            int stok = angka("Jumlah stok: ");

            validasiTahun(tahun);
            validasiStok(stok);

            // POLYMORPHISM: objek berbeda menggunakan referensi superclass
            Buku buku;

            if (jenis == 1) {
                buku = new BukuFiksi(judul, penulis, tahun, stok);
            } else {
                buku = new BukuNonFiksi(judul, penulis, tahun, stok);
            }

            daftarBuku.add(buku);
            jumlahDipinjam.add(0);

            transaksi++;
            System.out.println("Buku berhasil ditambahkan!");

        } catch (IllegalArgumentException e) {
            System.out.println("Kesalahan: " + e.getMessage());

        } finally {
            System.out.println("Proses tambah buku selesai.");
        }
    }

    // METHOD: memilih buku berdasarkan nomor
    static int pilihBuku() {
        if (daftarBuku.isEmpty()) {
            System.out.println("Belum ada data buku.");
            return -1;
        }

        tampilkanSemua();

        int nomor = angka("Pilih nomor buku: ");

        if (nomor < 1 || nomor > daftarBuku.size()) {
            System.out.println("Nomor buku tidak tersedia.");
            return -1;
        }

        return nomor - 1;
    }

    // METHOD: menampilkan seluruh buku
    static void tampilkanSemua() {
        System.out.println("\n=== DAFTAR BUKU ===");

        if (daftarBuku.isEmpty()) {
            System.out.println("Belum ada data buku.");
            return;
        }

        for (int i = 0; i < daftarBuku.size(); i++) {
            Buku b = daftarBuku.get(i);

            System.out.println("\nNomor: " + (i + 1));
            System.out.println("Jenis: " + b.getJenis());
            System.out.println("Judul: " + b.getJudul());
            System.out.println("Penulis: " + b.getPenulis());
            System.out.println("Tahun: " + b.getTahun());
            System.out.println("Stok: " + b.getStok());
        }
    }

    // METHOD: meminjam buku
    static void pinjamBuku() {
        int index = pilihBuku();

        if (index == -1) {
            return;
        }

        Buku b = daftarBuku.get(index);

        if (b.getStok() > 0) {
            b.setStok(b.getStok() - 1);

            jumlahDipinjam.set(
                index, jumlahDipinjam.get(index) + 1
            );

            transaksi++;
            System.out.println("Buku berhasil dipinjam.");
        } else {
            System.out.println("Stok buku habis.");
        }
    }

    // METHOD: menambahkan stok buku
    static void tambahStok() {
        int index = pilihBuku();

        if (index == -1) {
            return;
        }

        try {
            int tambahan = angka("Jumlah tambahan stok: ");

            if (tambahan <= 0) {
                throw new IllegalArgumentException(
                    "Jumlah tambahan harus lebih dari 0."
                );
            }

            Buku b = daftarBuku.get(index);
            b.setStok(b.getStok() + tambahan);

            transaksi++;
            System.out.println("Stok berhasil ditambahkan.");

        } catch (IllegalArgumentException e) {
            System.out.println("Kesalahan: " + e.getMessage());
        }
    }

    // METHOD: mengubah data buku
    static void ubahBuku() {
        int index = pilihBuku();

        if (index == -1) {
            return;
        }

        try {
            System.out.print("Judul baru: ");
            String judul = input.nextLine();

            System.out.print("Penulis baru: ");
            String penulis = input.nextLine();

            int tahun = angka("Tahun terbit baru: ");

            validasiTahun(tahun);

            Buku b = daftarBuku.get(index);
            b.setJudul(judul);
            b.setPenulis(penulis);
            b.setTahun(tahun);

            transaksi++;
            System.out.println("Data buku berhasil diubah.");

        } catch (IllegalArgumentException e) {
            System.out.println("Kesalahan: " + e.getMessage());
        }
    }

    // METHOD: mengembalikan buku
    static void kembalikanBuku() {
        int index = pilihBuku();

        if (index == -1) {
            return;
        }

        if (jumlahDipinjam.get(index) > 0) {
            Buku b = daftarBuku.get(index);

            b.setStok(b.getStok() + 1);

            jumlahDipinjam.set(
                index, jumlahDipinjam.get(index) - 1
            );

            transaksi++;
            System.out.println("Buku berhasil dikembalikan.");
        } else {
            System.out.println("Buku ini belum dipinjam.");
        }
    }

    // MAIN METHOD: menjalankan program utama
    public static void main(String[] args) {

        int pilih;

        do {
            System.out.println("\n=== SISTEM PERPUSTAKAAN ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampilkan Semua Buku");
            System.out.println("3. Pinjam Buku");
            System.out.println("4. Tambah Stok");
            System.out.println("5. Ubah Data Buku");
            System.out.println("6. Kembalikan Buku");
            System.out.println("7. Keluar");

            pilih = angka("Pilih menu: ");

            // SWITCH CASE: menjalankan menu sesuai pilihan
            switch (pilih) {
                case 1:
                    tambahBuku();
                    break;

                case 2:
                    tampilkanSemua();
                    break;

                case 3:
                    pinjamBuku();
                    break;

                case 4:
                    tambahStok();
                    break;

                case 5:
                    ubahBuku();
                    break;

                case 6:
                    kembalikanBuku();
                    break;

                case 7:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilih != 7);

        System.out.println("\nTotal transaksi: " + transaksi);
        input.close();
    }
}
