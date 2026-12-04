
package Pertemuan_10.hewan;

import java.util.Scanner;

// MAIN CLASS
public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String ulang = "y";

        // PERULANGAN INPUT DATA
        while (ulang.equalsIgnoreCase("y")) {

            // MENU PILIHAN HEWAN
            System.out.println("\n===== PILIHAN HEWAN =====");
            System.out.println("1. Kucing");
            System.out.println("2. Ikan");
            System.out.println("3. Burung");
            System.out.print("Pilih hewan (1-3): ");
            int pilihan = input.nextInt();
            input.nextLine();

            // INPUT DATA HEWAN
            System.out.print("Masukkan nama: ");
            String nama = input.nextLine();

            System.out.print("Masukkan umur: ");
            int umur = input.nextInt();
            input.nextLine();

            System.out.print("Masukkan habitat: ");
            String habitat = input.nextLine();

            System.out.print("Masukkan makanan: ");
            String makanan = input.nextLine();

            System.out.print("Masukkan kemampuan: ");
            String kemampuan = input.nextLine();

            // POLYMORPHISM
            Hewan hewan;

            if (pilihan == 1) {
                hewan = new Kucing(nama, umur, habitat, makanan, kemampuan);
            } else if (pilihan == 2) {
                hewan = new Ikan(nama, umur, habitat, makanan, kemampuan);
            } else if (pilihan == 3) {
                hewan = new Burung(nama, umur, habitat, makanan, kemampuan);
            } else {
                System.out.println("Pilihan tidak tersedia!");
                continue;
            }

            // MENAMPILKAN DATA
            hewan.info();

            // INPUT ULANG
            System.out.print("\nInput data hewan lagi? (y/n): ");
            ulang = input.nextLine();
        }

        System.out.println("\nProgram selesai. Terima kasih!");
        input.close();
    }
}
