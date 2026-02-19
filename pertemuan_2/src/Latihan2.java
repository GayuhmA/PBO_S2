import java.util.Scanner;

public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("MENGHITUNG LUAS SEGITIGA");
        System.out.print("Masukkan alas: ");
        int alas = input.nextInt();
        System.out.print("Masukkan tinggi: ");
        int tinggi = input.nextInt();

        double hasil = (alas * tinggi) / 2;
        System.out.println("Hasil luas segitiga adalah: " + hasil);
    }
}