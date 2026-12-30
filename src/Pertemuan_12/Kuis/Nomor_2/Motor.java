package Pertemuan_12.Kuis.Nomor_2;

// Subclass Motor
public class Motor extends Kendaraan {
    public Motor() {
        super("Motor", 2000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }
}
