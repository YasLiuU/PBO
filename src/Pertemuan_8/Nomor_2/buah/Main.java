package buah;

public class Main {
    public static void main(String[] args) {

        Apple apel = new Apple("Merah", "Manis");
        Mango mangga = new Mango("Kuning", "Manis");
        Banana pisang = new Banana("Kuning", "Manis");

        System.out.println("=== DATA BUAH APEL ===");
        apel.tampilkanInfo();

        System.out.println("\n=== DATA BUAH MANGGA ===");
        mangga.tampilkanInfo();

        System.out.println("\n=== DATA BUAH PISANG ===");
        pisang.tampilkanInfo();
    }
}