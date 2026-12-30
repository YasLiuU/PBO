package Pertemuan_12.Kuis.Nomor_1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Kucing");
        System.out.println("2. Anjing");

        try {
            System.out.print("Masukkan pilihan: ");
            int pilihan = input.nextInt();

            // Polymorphism: referensi superclass menampung objek subclass
            Hewan hewan;

            if (pilihan == 1) {
                hewan = new Kucing();
                System.out.println("Hewan yang dipilih: Kucing");
            } else if (pilihan == 2) {
                hewan = new Anjing();
                System.out.println("Hewan yang dipilih: Anjing");
            } else {
                System.out.println("Pilihan hewan tidak tersedia.");
                input.close();
                return;
            }

            System.out.print("Suara hewan: ");
            hewan.suara();

        } catch (InputMismatchException e) {
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");
        }

        input.close();
    }
}
