package Pertemuan_10.hewan;

// SUPERCLASS
public class Hewan {

    // ENCAPSULATION
    private String nama;
    private int umur;
    private String habitat;
    private String makanan;
    private String kemampuan;

    protected String jenisHewan;

    // CONSTRUCTOR
    public Hewan(String nama, int umur, String habitat,
                 String makanan, String kemampuan, String jenisHewan) {
        this.nama = nama;
        this.umur = umur;
        this.habitat = habitat;
        this.makanan = makanan;
        this.kemampuan = kemampuan;
        this.jenisHewan = jenisHewan;
    }

    // GETTER DAN SETTER
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public String getMakanan() {
        return makanan;
    }

    public void setMakanan(String makanan) {
        this.makanan = makanan;
    }

    public String getKemampuan() {
        return kemampuan;
    }

    public void setKemampuan(String kemampuan) {
        this.kemampuan = kemampuan;
    }

    // METHOD INFORMASI
    public void info() {
        System.out.println("\n===== INFORMASI HEWAN =====");
        System.out.println("Nama      : " + nama);
        System.out.println("Umur      : " + umur + " tahun");
        System.out.println("Jenis     : " + jenisHewan);
        System.out.println("Habitat   : " + habitat);
        System.out.println("Makanan   : " + makanan);
        kemampuan();
    }

    // METHOD POLYMORPHISM
    public void kemampuan() {
        System.out.println("Kemampuan : " + kemampuan);
    }
}