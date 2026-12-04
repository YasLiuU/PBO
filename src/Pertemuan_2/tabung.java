import java.util.Scanner;

public class tabung {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari: ");
        double j = input.nextDouble();

        System.out.print("Masukkan tinggi: ");
        double t = input.nextDouble();

        double volume = 3.14 * j * j * t;

        System.out.println("Volume tabung = " + volume);
    }
}