package Tugas_Projek.Perpustakaan;

// INHERITANCE: BukuNonFiksi mewarisi class Buku
public class BukuNonFiksi extends Buku {

    // CONSTRUCTOR: memanggil constructor superclass
    public BukuNonFiksi(String judul, String penulis, int tahun, int stok) {
        super(judul, penulis, tahun, stok);
    }

    // OVERRIDE: mengubah method getJenis()
    @Override
    public String getJenis() {
        return "Buku Nonfiksi";
    }
}