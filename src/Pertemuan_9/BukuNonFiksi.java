
// INHERITANCE: BukuNonFiksi mewarisi class Buku
public class BukuNonFiksi extends Buku {

    // CONSTRUCTOR: memanggil constructor superclass menggunakan super()
    public BukuNonFiksi(String judul, String penulis, int tahun, int stok) {
        super(judul, penulis, tahun, stok);
    }
}
