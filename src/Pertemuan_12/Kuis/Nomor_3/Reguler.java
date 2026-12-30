// Subclass Reguler mewarisi Pengiriman
public class Reguler extends Pengiriman {
    public Reguler() {
        super("Reguler");
    }

    @Override
    public int getTarifPerKg() {
        return 10000;
    }

    @Override
    public int getBiayaTambahan() {
        return 0;
    }

    @Override
    public int hitungBiaya(int berat) {
        return (berat * getTarifPerKg()) + getBiayaTambahan();
    }
}
