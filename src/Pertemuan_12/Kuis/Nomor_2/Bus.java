package Pertemuan_12.Kuis.Nomor_2;

// Subclass Bus
public class Bus extends Kendaraan {
    public Bus() {
        super("Bus", 10000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }
}
