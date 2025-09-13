import java.util.Scanner;

public class Problema1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Introdu n: ");  
        int n = in.nextInt();  

        // afișare crescător
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // afișare descrescător
        for (int i = n; i >= 1; i--) {
            System.out.print(i + " ");
        }
    }
}
