import java.util.Scanner;

// CLASS BUKU: menerapkan Encapsulation
class BukuP5 {

    // Atribut dibuat private
    private String judul;
    private String penulis;
    private int tahun;
    private int stok;

    // Constructor
    public BukuP5(String judul, String penulis, int tahun, int stok) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahun = tahun;
        this.stok = stok;
    }

    // GETTER: mengambil nilai atribut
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

    // SETTER: mengubah nilai atribut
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
}

// CLASS UTAMA
public class Pertemuan5 {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        // Membuat objek buku
        BukuP5 buku = new BukuP5("Laskar Pelangi", "Iyas", 2005, 5);

        int pilihan;

        do {
            System.out.println("\n=== MENU PERPUSTAKAAN ===");
            System.out.println("1. Tampilkan Data Buku");
            System.out.println("2. Ubah Data Buku");
            System.out.println("3. Tambah Stok");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    System.out.println("\n=== DATA BUKU ===");
                    System.out.println("Judul: " + buku.getJudul());
                    System.out.println("Penulis: " + buku.getPenulis());
                    System.out.println("Tahun: " + buku.getTahun());
                    System.out.println("Stok: " + buku.getStok());
                    break;

                case 2:
                    System.out.print("Masukkan judul baru: ");
                    buku.setJudul(input.nextLine());

                    System.out.print("Masukkan penulis baru: ");
                    buku.setPenulis(input.nextLine());

                    System.out.print("Masukkan tahun terbit baru: ");
                    int tahun = input.nextInt();
                    buku.setTahun(tahun);

                    System.out.println("Data buku berhasil diubah.");
                    break;

                case 3:
                    System.out.print("Jumlah stok tambahan: ");
                    int tambahan = input.nextInt();

                    if (tambahan > 0) {
                        buku.setStok(buku.getStok() + tambahan);
                        System.out.println("Stok berhasil ditambahkan.");
                    } else {
                        System.out.println("Jumlah harus lebih dari 0.");
                    }
                    break;

                case 4:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 4);

        input.close();
    }
}
