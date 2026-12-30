// Multilevel inheritance: ExpressPremium mewarisi Express
public class ExpressPremium extends Express {
    public ExpressPremium() {
        super();
        namaLayanan = "Express Premium";
    }

    @Override
    public int getBiayaTambahan() {
        return super.getBiayaTambahan() + 10000;
    }

    @Override
    public int hitungBiaya(int berat) {
        // Memakai perhitungan Express, lalu menambahkan Rp10.000
        return super.hitungBiaya(berat) + 10000;
    }
}
