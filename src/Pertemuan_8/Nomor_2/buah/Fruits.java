package buah;

public class Fruits {
    String warna;
    String rasa;

    public Fruits(String warna, String rasa) {
        this.warna = warna;
        this.rasa = rasa;
    }

    public void tampilkanInfo() {
        System.out.println("Warna : " + warna);
        System.out.println("Rasa  : " + rasa);
    }
}