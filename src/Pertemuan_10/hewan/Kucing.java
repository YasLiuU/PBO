package Pertemuan_10.hewan;

// SUBCLASS KUCING
public class Kucing extends Hewan {

    public Kucing(String nama, int umur, String habitat,
                  String makanan, String kemampuan) {
        super(nama, umur, habitat, makanan, kemampuan, "Kucing");
    }

    @Override
    public void kemampuan() {
        super.kemampuan();
    }
}