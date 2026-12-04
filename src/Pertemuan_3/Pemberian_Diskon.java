import java.util.Scanner;

public class Pemberian_Diskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Total pembelian: Rp");
        double total = input.nextDouble();

        double diskon = 0;

        if (total >= 100000) {
            diskon = total * 0.10;
        }

        System.out.println("Diskon: Rp" + diskon);
        System.out.println("Total bayar: Rp" + (total - diskon));
    }
}