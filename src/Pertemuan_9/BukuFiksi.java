
// INHERITANCE: BukuFiksi mewarisi class Buku menggunakan extends
public class BukuFiksi extends Buku {

    // CONSTRUCTOR: menerima data buku dan meneruskannya ke superclass
    public BukuFiksi(String judul, String penulis, int tahun, int stok) {
        super(judul, penulis, tahun, stok);
    }
}
