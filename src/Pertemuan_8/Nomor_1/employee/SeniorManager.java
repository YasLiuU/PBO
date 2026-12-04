package employee;

public class SeniorManager extends Manager {
    int jumlahTim;

    public SeniorManager(String nama, double gaji,
                         String departemen, int jumlahTim) {
        super(nama, gaji, departemen);
        this.jumlahTim = jumlahTim;
    }

    public void tampilkanSeniorManager() {
        tampilkanManager();
        System.out.println("Jumlah Tim : " + jumlahTim);
    }
}