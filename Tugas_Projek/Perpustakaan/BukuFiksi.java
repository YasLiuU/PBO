package Tugas_Projek.Perpustakaan;

// INHERITANCE: BukuFiksi mewarisi class Buku
public class BukuFiksi extends Buku {

    // CONSTRUCTOR: meneruskan data ke superclass
    public BukuFiksi(String judul, String penulis, int tahun, int stok) {
        super(judul, penulis, tahun, stok);
    }

    // OVERRIDE: mengubah method getJenis()
    @Override
    public String getJenis() {
        return "Buku Fiksi";
    }
}