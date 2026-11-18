
package vscode.atvs;
import java.util.Random;

public class atv2 {
    public static void main(String[] args) {
        Random aleatorio = new Random();
        int[] x = new int[20];
        int contador = 0;
        for(int i = 0; i < x.length; i++){
            x[i] = aleatorio.nextInt(6);
        }

        System.out.println("Vetor:");
        for(int i = 0; i < x.length; i++){
            System.out.print(x[i] + " ");

            if(x[i] == 3){
                contador++;
            }
        }
        System.out.println("O numero 3 aparece " + contador + " vezes");
    }
}
