 import java.util.Scanner;
public class PalavraVertical{
    public static void main(String[] args) {
         Scanner ler = new Scanner(System.in);
         System.out.println("Informe uma palavra: ");
        String palavra = ler.nextLine();
        for(int i = 0 ; i < palavra.length() ; i++){
            char caracter = palavra.charAt(i);
            System.out.println(caracter);
        }
    }
}
