import java.util.Scanner;

public class Problema2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Introdu limita minima de varsta: ");
        int a = in.nextInt();

        System.out.print("Introdu limita maxima de varsta : ");
        int b = in.nextInt();

        System.out.print("Introdu varsta lui Gigel: ");
        int n = in.nextInt();

        if (a < 1 || b < 1 || n < 1 || a > 1000 || b > 1000 || n > 1000 || a > b) {
            System.out.println("Date de intrare invalide!");
        } else if (n >= a && n <= b) {
            System.out.println("DA, POATE PARTICIPA");
        } else {
            System.out.println("NU, NU POATE PARTICIPA");
        }
    }
}
