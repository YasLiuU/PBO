// Superclass Pengiriman
public class Pengiriman {
    protected String namaLayanan;
    protected int berat;

    public Pengiriman(String namaLayanan) {
        this.namaLayanan = namaLayanan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public int getBerat() {
        return berat;
    }

    // Validasi berat menggunakan throw dan throws
    public void setBerat(int berat) throws Exception {
        if (berat < 1) {
            throw new Exception("Berat barang minimal 1 kg.");
        }
        if (berat > 50) {
            throw new Exception("Berat barang tidak boleh lebih dari 50 kg.");
        }
        this.berat = berat;
    }

    public int getTarifPerKg() {
        return 0;
    }

    public int getBiayaTambahan() {
        return 0;
    }

    public int hitungBiaya(int berat) {
        return (berat * getTarifPerKg()) + getBiayaTambahan();
    }
}
