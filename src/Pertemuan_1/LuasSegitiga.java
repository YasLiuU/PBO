import java.util.Scanner;

public class LuasSegitiga {
    // Fungsi
    static double hitungLuas(double alas, double tinggi) {
        return 0.5 * alas * tinggi;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input alas
        System.out.print("Masukkan alas segitiga: ");
        double alas = input.nextDouble();

        // Input tinggi
        System.out.print("Masukkan tinggi segitiga: ");
        double tinggi = input.nextDouble();

        // Menghitung luas
        double luas = 0.5 * alas * tinggi;

        // Menampilkan hasil
        System.out.println("Luas segitiga = " + luas);

        input.close();
    }

}