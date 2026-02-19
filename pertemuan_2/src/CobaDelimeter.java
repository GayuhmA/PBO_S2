import java.util.Scanner;

public class CobaDelimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useDelimiter("\\s*-\\s*|\\s+");
        System.out.println(input.next());
        System.out.println(input.next());
        System.out.println(input.next());
        System.out.println(input.next());
        input.close();
    }
}
