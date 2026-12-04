package Pertemuan_10.hewan;

// SUBCLASS BURUNG
public class Burung extends Hewan {

    public Burung(String nama, int umur, String habitat,
                  String makanan, String kemampuan) {
        super(nama, umur, habitat, makanan, kemampuan, "Burung");
    }

    @Override
    public void kemampuan() {
        super.kemampuan();
    }
}