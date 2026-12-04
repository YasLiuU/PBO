class Buku {
    String judul;
    int stok;

    Buku(String judul, int stok) {
        this.judul = judul;
        this.stok = stok;
    }
}

public class Reference_Variables {

    static void tampilkanBuku(Buku buku) {
        System.out.println("Judul: " + buku.judul);
        System.out.println("Stok: " + buku.stok);
    }

    static void tambahStok(Buku buku) {
        buku.stok += 5;
    }

    public static void main(String[] args) {
        Buku buku1 = new Buku("Pemrograman Java", 10);

        tampilkanBuku(buku1);

        tambahStok(buku1);

        System.out.println("Setelah stok ditambah:");
        tampilkanBuku(buku1);
    }
}