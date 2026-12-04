public class Simple_Variables {

    static void hitungTotal(int harga, int jumlah) {
        int total = harga * jumlah;

        System.out.println("Harga Buku: " + harga);
        System.out.println("Jumlah Buku: " + jumlah);
        System.out.println("Total Harga: " + total);
    }

    public static void main(String[] args) {
        int hargaBuku = 10000;
        int jumlahBuku = 3;

        hitungTotal(hargaBuku, jumlahBuku);
    }
}