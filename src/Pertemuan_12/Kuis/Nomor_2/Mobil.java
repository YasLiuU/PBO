package Pertemuan_12.Kuis.Nomor_2;

// Subclass Mobil
public class Mobil extends Kendaraan {
    public Mobil() {
        super("Mobil", 5000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }
}
