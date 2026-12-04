import java.util.Scanner;

public class Menentukan_Bilangan_Terbesar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Bilangan pertama: ");
        int a = input.nextInt();

        System.out.print("Bilangan kedua: ");
        int b = input.nextInt();

        if (a > b) {
            System.out.println("Bilangan terbesar: " + a);
        } else if (b > a) {
            System.out.println("Bilangan terbesar: " + b);
        } else {
            System.out.println("Kedua bilangan sama");
        }
    }
}