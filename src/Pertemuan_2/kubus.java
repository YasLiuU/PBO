import java.util.Scanner;

public class kubus {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double sisi, volume, luasPermukaan;

        System.out.print("Masukkan sisi kubus: ");
        sisi = input.nextDouble();

        volume = sisi * sisi * sisi;
        luasPermukaan = 6 * sisi * sisi;

        System.out.println("Volume kubus = " + volume);
        System.out.println("Luas permukaan kubus = " + luasPermukaan);
    }
    
}
