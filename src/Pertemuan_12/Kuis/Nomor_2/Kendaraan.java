package Pertemuan_12.Kuis.Nomor_2;

// Superclass
public class Kendaraan {
    protected String jenisKendaraan;
    protected int tarifPerJam;

    public Kendaraan(String jenisKendaraan, int tarifPerJam) {
        this.jenisKendaraan = jenisKendaraan;
        this.tarifPerJam = tarifPerJam;
    }

    public String getJenisKendaraan() {
        return jenisKendaraan;
    }

    public int getTarifPerJam() {
        return tarifPerJam;
    }

    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }
}
