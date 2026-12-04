
import java.util.Scanner;

// Class Buku dengan konsep Encapsulation
class BukuP6 {
    private String judul;
    private String penulis;
    private int tahun;
    private int stok;

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public void setTahun(int tahun) {
        if (tahun > 0) {
            this.tahun = tahun;
        }
    }

    public void setStok(int stok) {
        if (stok >= 0) {
            this.stok = stok;
        }
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public int getTahun() {
        return tahun;
    }

    public int getStok() {
        return stok;
    }
}

// Class Perpustakaan
class PerpustakaanP6 {
    private BukuP6 buku;

    public void setBuku(BukuP6 buku) {
        this.buku = buku;
    }

    public void tampilkanBuku() {
        System.out.println("\n=== DATA BUKU ===");
        System.out.println("Judul   : " + buku.getJudul());
        System.out.println("Penulis : " + buku.getPenulis());
        System.out.println("Tahun   : " + buku.getTahun());
        System.out.println("Stok    : " + buku.getStok());
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            buku.setStok(buku.getStok() + jumlah);
            System.out.println("Stok berhasil ditambahkan!");
        } else {
            System.out.println("Jumlah harus lebih dari 0!");
        }
    }

    public void pinjamBuku() {
        if (buku.getStok() > 0) {
            buku.setStok(buku.getStok() - 1);
            System.out.println("Buku berhasil dipinjam!");
        } else {
            System.out.println("Stok buku habis!");
        }
    }
}

// Main Program
public class Pertemuan6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        BukuP6 buku = new BukuP6();
        PerpustakaanP6 perpustakaan = new PerpustakaanP6();

        buku.setJudul("Laskar Pelangi");
        buku.setPenulis("Iyas");
        buku.setTahun(2005);
        buku.setStok(5);

        perpustakaan.setBuku(buku);

        int pilihan;

        do {
            System.out.println("\n=== MENU PERPUSTAKAAN ===");
            System.out.println("1. Tampilkan Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Tambah Stok");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    perpustakaan.tampilkanBuku();
                    break;

                case 2:
                    perpustakaan.pinjamBuku();
                    break;

                case 3:
                    System.out.print("Jumlah stok tambahan: ");
                    int jumlah = input.nextInt();
                    perpustakaan.tambahStok(jumlah);
                    break;

                case 4:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 4);

        input.close();
    }
}
