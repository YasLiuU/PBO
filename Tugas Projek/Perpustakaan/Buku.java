// CLASS: Buku sebagai superclass atau class induk
public class Buku {

    // ENCAPSULATION: atribut dibuat private agar tidak bisa diakses langsung dari luar class
    private String judul, penulis;
    private int tahun, stok;

    // CONSTRUCTOR: memberikan nilai awal ketika objek Buku dibuat
    public Buku(String judul, String penulis, int tahun, int stok) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahun = tahun;
        this.stok = stok;
    }

    // GETTER: mengambil nilai dari atribut private
    public String getJudul() { return judul; }
    public String getPenulis() { return penulis; }
    public int getTahun() { return tahun; }
    public int getStok() { return stok; }

    // SETTER: mengubah nilai dari atribut private
    public void setJudul(String judul) { this.judul = judul; }
    public void setPenulis(String penulis) { this.penulis = penulis; }
    public void setTahun(int tahun) { this.tahun = tahun; }
    public void setStok(int stok) { this.stok = stok; }

    // METHOD: mengembalikan jenis buku umum
    public String getJenis() {
        return "Buku Umum";
    }
}
