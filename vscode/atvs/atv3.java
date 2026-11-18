
package vscode.atvs;
import java.util.Random;

public class atv3 {
    public static void main(String[] args) {

        int linha=0, coluna=0, principal=0,
            secundaria=0, total=0;

        Random aleatorio = new Random();
        int[][] x = new int[5][5];

        for(int i = 0; i < x.length; i++){
            for(int j = 0; j < x[i].length; j++){
                x[i][j] = aleatorio.nextInt(10)+1;
            }
        }

        for(int j = 0; j < x[3].length; j++){
            linha += x[3][j];
        }

        for(int g = 0; g < x.length; g++){
            coluna += x[g][1];
        }

        for(int k = 0; k < x.length; k++){
            principal += x[k][k];
        }

        for(int l = 0; l < x.length; l++){
            secundaria += x[l][x.length - 1 - l];
        }

        for(int m = 0; m < x.length; m++){
            for(int n = 0; n < x[m].length; n++){
                total += x[m][n];
            }
        }

        System.out.println("Soma da linha 4: " + linha);
        System.out.println("Soma da coluna 2: " + coluna);
        System.out.println("Soma da diagonal principal: " + principal);
        System.out.println("Soma da diagonal secundaria: " + secundaria);
        System.out.println("Soma total: " + total);
    }
}
