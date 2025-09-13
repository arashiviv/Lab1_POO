import java.util.Scanner;

public class Problema3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Introduceti numarul n: ");
        int n = in.nextInt();

        int pare = 0;
        int impare = 0;

        System.out.print("Introduceti elementele sirului: ");
        for (int i = 0; i < n; i++) {
            int x = in.nextInt();
            if (x % 2 == 0) {
                pare++;
            } else {
                impare++;
            }
        }

        
        int C = Math.abs(pare - impare);
        System.out.println("Valoarea absoluta este: " + C);
    }
}
