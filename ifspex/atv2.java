package ifspex;

import java.util.Scanner;
import java.security.SecureRandom;
import java.util.Random;

public class atv2 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Random aleatorio = new Random();
             int resposta, tentativa = 200, contagem = 0;
             double pontos ;
             resposta = aleatorio.nextInt(((100 - 1) + 1) + 1);
             while (tentativa != resposta){
                System.out.println("Informe sua tentativa pra acertar o numero sorteado: ");
                System.out.println("O intervalo do numero é de 1 a 100 !!!");
                tentativa = sc.nextInt();
                sc.nextLine();
                if( tentativa < resposta){
                    System.out.println("Sua tentativa foi menor que o numero sorteado !!");
                    int distancia = Math.max(resposta, tentativa) - Math.min(resposta, tentativa);
                    System.out.println("A distancia entre a resposta e sua tentativa é de: " + distancia);
                }
                else if (tentativa > resposta){
                    System.out.println("Sua tentativa foi maior que o numero sorteado! ");
                    int distancia = Math.max(resposta, tentativa) - Math.min(resposta, tentativa);                    
                    System.out.println("A distancia entre a resposta e sua tentativa é de: " + distancia);
                }
                contagem++;
        }
        pontos = Math.round(1000.0 / contagem);    
        System.out.println("Voce acertou o numero em " + contagem + " Tentativas !!");
        System.out.println("Voce fez : " + pontos + " Pontos !!");
    }    
}
