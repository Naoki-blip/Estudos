
import java.util.Scanner;

public class Combinador {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe sua 1° palavra:");
        String P1 = ler.nextLine().trim();

        System.out.println("Informe sua 2° palavra:");
        String P2 = ler.nextLine().trim();

        int menor = Math.min(P1.length(), P2.length());

        for (int i = 0; i < menor; i++) {
            System.out.print(P1.charAt(i));
            System.out.print(P2.charAt(i));
        }

        if (P1.length() > P2.length()) {
            for (int i = menor; i < P1.length(); i++) {
                System.out.print(P1.charAt(i));
            }
        } else if (P2.length() > P1.length()) {
            for (int i = menor; i < P2.length(); i++) {
                System.out.print(P2.charAt(i));
            }
        }

        System.out.println();
        ler.close();
    }
}
