import java.util.Scanner;

public class Latihan1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("MENGHITUNG LUAS BALOK");
        System.out.print("Masukkan panjang: ");
        int panjang = input.nextInt();
        System.out.print("Masukkan lebar: ");
        int lebar = input.nextInt();
        System.out.print("Masukkan tinggi: ");
        int tinggi = input.nextInt();

        int hasil = panjang * lebar * tinggi;

        System.out.println("Hasil luas balok adalah: " + hasil);
    }
}