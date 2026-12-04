package person;

public class PersonActivity extends Person
        implements Student, Employee {

    public PersonActivity(String nama, int umur) {
        super(nama, umur);
    }

    public void belajar() {
        System.out.println("Aktivitas : Sedang belajar");
    }

    public void bekerja() {
        System.out.println("Aktivitas : Sedang bekerja");
    }
}