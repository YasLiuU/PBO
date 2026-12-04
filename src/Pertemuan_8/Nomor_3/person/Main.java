package person;

public class Main {
    public static void main(String[] args) {

        PersonActivity orang = new PersonActivity("Iyas", 19);

        System.out.println("=== DATA PERSON ===");
        orang.tampilkanData();
        orang.belajar();
        orang.bekerja();
    }
}