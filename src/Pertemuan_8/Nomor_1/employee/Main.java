package employee;

public class Main {
    public static void main(String[] args) {
        SeniorManager sm = new SeniorManager(
            "Iyas", 15000000, "IT", 5
        );

        System.out.println("=== DATA SENIOR MANAGER ===");
        sm.tampilkanSeniorManager();
    }
}