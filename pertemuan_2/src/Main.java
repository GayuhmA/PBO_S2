import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== MENU LATIHAN JAVA ===");
        System.out.println("1. Menghitung luas balok");
        System.out.println("2. Menghitung luas segitiga");
        System.out.println("3. Konversi galon");
        System.out.print("Pilih nomor latihan yang ingin dijalankan: ");

        int pilihan = input.nextInt();

        System.out.println("--------------------------");

        switch (pilihan) {
            case 1:
                Latihan1.main(args);
                break;
            case 2:
                Latihan2.main(args);
                break;
            case 3:
                Latihan3.main(args);
                break;
            default:
                System.out.println("Pilihan tidak tersedia");
        }

        System.out.println("--------------------------");
    }
}