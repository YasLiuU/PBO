import java.util.Scanner;

class Mahasiswa {
    private String nama, nim;
    private double  nilaiTugas, nilaiUTS, nilaiUAS ;

    // Constructor
    public Mahasiswa(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }

    // Getter dan Setter
    public String getNim() 
    { 
        return nim;
    }

    public void setNim(String nim) 
    { 
        this.nim = nim; 
    }

    public String getNama() 
    { 
        return nama; 
    }

    public void setNama(String nama) 
    { 
        this.nama = nama; 
    }

    public double getNilaiTugas() 
    { 
        return nilaiTugas; 
    }

    public void setNilaiTugas(double nilaiTugas) {
        if (nilaiTugas >= 0 && nilaiTugas <= 100) {
            this.nilaiTugas = nilaiTugas;
        }
    }

    public double getNilaiUTS() 
    { 
        return nilaiUTS; 
    }

    public void setNilaiUTS(double nilaiUTS) {
        if (nilaiUTS >= 0 && nilaiUTS <= 100) {
            this.nilaiUTS = nilaiUTS;
        }
    }

    public double getNilaiUAS() 
    { 
        return nilaiUAS; 
    }
    
    public void setNilaiUAS(double nilaiUAS) {
        if (nilaiUAS >= 0 && nilaiUAS <= 100) {
            this.nilaiUAS = nilaiUAS;
        }
    }

    public double hitungNilaiAkhir() {
        double hasil = (this.nilaiTugas * 0.30) + (this.nilaiUTS * 0.30) + (this.nilaiUAS * 0.40);
        return hasil;
    }

    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public void tampilkanData() {
        System.out.printf("Nilai Akhir : %.2f\n", hitungNilaiAkhir());
        System.out.println("Status      : " + tentukanStatus());
    }
}



public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("\n=== HASIL PENILAIAN MAHASISWA ===");

        System.out.print("Masukkan NIM         : ");
        String Nim = input.nextLine();

        System.out.print("Masukkan Nama        : ");
        String Nama = input.nextLine();

        System.out.print("Masukkan Nilai Tugas : ");
        double Tugas = input.nextDouble();

        if (Tugas < 0 || Tugas > 100) {
            System.out.println("Nilai Tugas tidak valid! Harus 0-100.");
            input.close();
            return;
        }

        System.out.print("Masukkan Nilai UTS   : ");
        double Uts = input.nextDouble();

        if (Uts < 0 || Uts > 100) {
            System.out.println("Nilai UTS tidak valid! Harus 0-100.");
            input.close();
            return;
        }

        System.out.print("Masukkan Nilai UAS   : ");
        double Uas = input.nextDouble();

        if (Uas < 0 || Uas > 100) {
            System.out.println("Nilai UAS tidak valid! Harus 0-100.");
            input.close();
            return;
        } 

        System.out.println();

        Mahasiswa mhs = new Mahasiswa(Nim, Nama, Tugas, Uts, Uas);

        mhs.tampilkanData();

        input.close();
    }
}

