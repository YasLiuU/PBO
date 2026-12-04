import java.util.Scanner;

public class belajar {


    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan jari jari : ");
        double j = input.nextDouble();

        double volume = (4.0 / 3) * 3.14 * j * j * j;

        System.out.println(" Volume bola : " + volume);

    }
}