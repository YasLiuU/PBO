package Pertemuan_10.hewan;

// SUBCLASS IKAN
public class Ikan extends Hewan {

    public Ikan(String nama, int umur, String habitat,
                String makanan, String kemampuan) {
        super(nama, umur, habitat, makanan, kemampuan, "Ikan");
    }

    @Override
    public void kemampuan() {
        super.kemampuan();
    }
}