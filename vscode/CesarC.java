package vscode;

import java.util.Scanner;
import java.util.Random;

public class CesarC {
 public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);
    Random aleatorio = new Random();
    System.out.println("Informe uma palavra para criptografa-la: ");
    String palavra = ler.nextLine();
    int chave = aleatorio.nextInt(7) -3;

    palavra = palavra.trim();
    palavra = palavra.toLowerCase();

    for(int i = 0 ; i < palavra.length() ; i++){

     char caracter = palavra.charAt(i);

     if(caracter >= 'a' && caracter <='z'){
        int atual = caracter - 'a';
        int novoP = (atual - chave + 26) % 26;
        char criptografado = (char) ('a' + novoP);
        System.out.println(criptografado);
     }   
     else{
        System.out.println("somente letras!!");
     }
    }
    System.out.println("Sua chave foi: " + (-chave));
    System.out.println("Para descriptografar, faça o caminho inverso e adicione: " + chave);
   }    
  }
