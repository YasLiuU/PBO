# Pertemuan 11 - Exception Handling

## Soal 1 — Tebak Output (try, catch, finally)

### Source Code

```java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};

        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }

        System.out.println("E");
    }
}
```

### Output

```text
A
C
D
E
```

### Penjelasan

Program mencetak A terlebih dahulu. Kemudian terjadi kesalahan karena indeks array yang diakses tidak tersedia. Kesalahan tersebut ditangani oleh catch sehingga mencetak C. Selanjutnya finally tetap dijalankan dan mencetak D, lalu program mencetak E. Huruf B tidak tercetak karena terjadi exception sebelumnya.

---

## Soal 2 — Identifikasi Jenis Exception

### Jawaban

1. `ArithmeticException`

   Terjadi karena program melakukan pembagian bilangan dengan nol (`15 / 0`).

2. `NullPointerException`

   Terjadi karena variabel nama bernilai null, tetapi program mencoba memanggil method `length()`.

3. `NumberFormatException`

   Terjadi karena teks `"sepuluh"` tidak dapat diubah menjadi tipe data integer menggunakan `Integer.parseInt()`.

4. `ArrayIndexOutOfBoundsException`

   Terjadi karena program mencoba mengakses indeks ke-5, padahal array hanya memiliki dua elemen dengan indeks 0 dan 1.

### Penjelasan

Setiap kesalahan memiliki jenis exception yang berbeda. Dengan mengetahui jenis exception, programmer dapat menentukan penanganan kesalahan yang sesuai.

---

## Soal 3 — Cari dan Perbaiki Bug (Debugging)

### Source Code Sebelum Perbaikan

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (Exception e) {
                System.out.println("Terjadi error!");
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
            }
        }

        sc.close();
    }
}
```

### Kesalahan pada Kode

1. Urutan blok catch salah. `Exception` diletakkan sebelum `InputMismatchException`, sehingga catch kedua tidak dapat dijalankan karena sudah ditangani oleh Exception.
2. Tidak terdapat perintah `sc.next()` untuk membuang input yang salah. Akibatnya, program dapat mengalami perulangan tanpa henti ketika menerima input yang bukan angka.

### Source Code Setelah Perbaikan

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.next();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }

        sc.close();
    }
}
```

### Output Setelah Perbaikan

```text
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```

### Penjelasan

Pada kode sebelum perbaikan, terdapat kesalahan urutan catch dan tidak ada perintah untuk membuang input yang salah. Setelah diperbaiki, InputMismatchException diletakkan sebelum Exception dan ditambahkan `sc.next()` untuk membuang input yang tidak sesuai. Dengan demikian, program dapat meminta input kembali sampai pengguna memasukkan angka yang benar.

---

## Soal 4 — Penggunaan throw dan throws

### Source Code

```java
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {

        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### Output

```text
Error: Saldo tidak mencukupi
```

### Penjelasan

Method `tarikSaldo()` digunakan untuk melakukan penarikan saldo. Jika jumlah penarikan kurang dari atau sama dengan nol, program akan melempar exception menggunakan `throw`.

Jika jumlah penarikan lebih besar dari saldo yang tersedia, program juga akan melempar exception dengan pesan saldo tidak mencukupi.

Kata kunci `throws` digunakan pada deklarasi method untuk menyatakan bahwa method dapat menghasilkan exception. Pada method `main()`, exception ditangani menggunakan blok `try-catch` dan pesan kesalahan ditampilkan menggunakan `e.getMessage()`.

---

## Soal 5 — Praktik Ngoding (Multi-catch + Loop + finally)

### Source Code

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                sc.nextLine();

            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa membagi dengan nol!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

### Contoh Output 1 — Input Berhasil

```text
Masukkan bilangan a: 20
Masukkan bilangan b: 4
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```

### Contoh Output 2 — Input Bukan Angka

```text
Masukkan bilangan a: abc
Input harus berupa angka!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 20
Masukkan bilangan b: 4
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```

### Contoh Output 3 — Pembagian dengan Nol

```text
Masukkan bilangan a: 20
Masukkan bilangan b: 0
Tidak bisa membagi dengan nol!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 20
Masukkan bilangan b: 5
Hasil pembagian: 4
--- Proses pengecekan selesai ---
```

### Penjelasan

Program meminta pengguna memasukkan dua bilangan bulat menggunakan Scanner. Perulangan `while (true)` digunakan agar pengguna dapat mengulangi input sampai proses pembagian berhasil.

Terdapat dua blok catch, yaitu `InputMismatchException` untuk menangani input yang bukan angka dan `ArithmeticException` untuk menangani pembagian dengan nol.

Blok finally digunakan untuk menampilkan pesan bahwa proses pengecekan telah selesai pada setiap percobaan, baik berhasil maupun mengalami exception.

Setelah pembagian berhasil, perintah `break` menghentikan perulangan.

---

## Kesimpulan

Dari praktikum Pertemuan 11 ini, saya memahami bahwa Exception Handling digunakan untuk menangani kesalahan yang terjadi saat program dijalankan. Java menyediakan try, catch, dan finally untuk mengelola kesalahan, sedangkan throw dan throws digunakan untuk melempar serta menyatakan exception. Dengan menggunakan Exception Handling, program dapat berjalan lebih aman dan tidak langsung berhenti ketika terjadi kesalahan input atau proses.
