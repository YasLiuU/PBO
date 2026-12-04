
import java.util.Scanner;

class Buku {
    String judul;
    String penulis;
    int tahunTerbit;

    public Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkanInfo() {
        System.out.println("\n=== DATA BUKU ===");
        System.out.println("Judul        : " + this.judul);
        System.out.println("Penulis      : " + this.penulis);
        System.out.println("Tahun Terbit : " + this.tahunTerbit);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Judul Buku 1   : ");
        String judul1 = input.nextLine();

        System.out.print("Masukkan Penulis Buku 1 : ");
        String penulis1 = input.nextLine();

        System.out.print("Masukkan Tahun Terbit   : ");
        int tahun1 = input.nextInt();
        input.nextLine();

        System.out.print("\nMasukkan Judul Buku 2   : ");
        String judul2 = input.nextLine();

        System.out.print("Masukkan Penulis Buku 2 : ");
        String penulis2 = input.nextLine();

        System.out.print("Masukkan Tahun Terbit   : ");
        int tahun2 = input.nextInt();

        Buku buku1 = new Buku(judul1, penulis1, tahun1);
        Buku buku2 = new Buku(judul2, penulis2, tahun2);

        buku1.tampilkanInfo();
        buku2.tampilkanInfo();

        input.close();
    }
}
