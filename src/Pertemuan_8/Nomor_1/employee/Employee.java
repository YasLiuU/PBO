package employee;

public class Employee {
    String nama;
    double gaji;

    public Employee(String nama, double gaji) {
        this.nama = nama;
        this.gaji = gaji;
    }

    public void tampilkanData() {
        System.out.println("Nama : " + nama);
        System.out.printf("Gaji : Rp%.0f%n", gaji);
    }
}