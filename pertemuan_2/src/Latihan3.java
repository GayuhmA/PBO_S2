import java.util.Scanner;

public class Latihan3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("KONVERSI GALON");

        double galon = 3.7854;

        System.out.print("Masukkan berapa galon: ");
        int jumlah = input.nextInt();

        double result = galon * jumlah;

        System.out.println("Hasil konversi: " + result + " liter");
    }
}
