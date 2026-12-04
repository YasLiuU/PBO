import java.util.Scanner;

public class KelilingLingkaran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double jarijari, keliling;

        System.out.print("Masukkan jari-jari: ");
        jarijari = input.nextDouble();

        keliling = 2 * Math.PI * jarijari;

        System.out.println("Keliling lingkaran = " + keliling);
    }
}