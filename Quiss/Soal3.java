import java.util.Scanner;

class Barang {
    private String kodeBarang;
    private String namaBarang;
    private double harga;
    private int stok;

    public Barang(String kodeBarang, String namaBarang, double harga, int stok) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        
        if (harga > 0) {
            this.harga = harga;
        } else {
            this.harga = 1; 
        }
        
        if (stok >= 0) {
            this.stok = stok;
        } else {
            this.stok = 0;
        }
    }

    public String getKodeBarang() { return kodeBarang; }
    public String getNamaBarang() { return namaBarang; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }
}