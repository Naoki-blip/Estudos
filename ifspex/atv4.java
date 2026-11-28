
package ifspex;

import java.util.Scanner;

public class atv4 {
    public static void main(String[] args) {
        String[] Palavras = new String[5];
        Scanner sc = new Scanner(System.in);
        String palavraString, comparacao;

        for(int i = 0; i < Palavras.length; i++){

            System.out.println("Informe uma palavra: ");
            palavraString = sc.nextLine();
            Palavras[i] = palavraString;

            System.out.println("Voce ja digitou " + (i + 1) + " Palavras");
        }

        for(int i = 0; i < Palavras.length; i++){

            if(Palavras[i].toUpperCase().startsWith("A")){
                System.out.println("Esta palavra comeca com 'A': ");
                System.out.println(Palavras[i]);
            }

            if(Palavras[i].toUpperCase().endsWith("O")){
                System.out.println("Esta palavra termina com 'O': ");
                System.out.println(Palavras[i]);
            }
        }

        for(int i = 0; i < Palavras.length; i++){

            System.out.println(Palavras[i].toLowerCase());

            if(Palavras[i].length() >= 3){
                System.out.println("Tres primeiros caracteres: " + Palavras[i].substring(0, 3));
            }

            System.out.println("Sua palavra comeca com essa letra (Unicode): " + Palavras[i].codePointAt(0));
        }

        System.out.println("Informe uma palavra para verificar sua existencia e posicao na lista: ");
        comparacao = sc.nextLine();
        int posicao = -1;
        for(int i = 0; i < Palavras.length; i++){

            if(Palavras[i].compareToIgnoreCase(comparacao) == 0){
                posicao = i;
            }
        }

        if(posicao != -1){
            System.out.println("Palavra encontrada na posicao: " + (posicao + 1));
        }
        else{
            System.out.println("Palavra nao encontrada!");
        }
    }
}
