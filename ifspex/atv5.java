
package ifspex;
import java.util.Scanner;

public class atv5 {
    public static void main(String[] args) {
        String[] trimestres = {"1º Trimestre", "2º Trimestre", "3º Trimestre", "4º Trimestre"};
        double[][] temperaturas = new double[2][4];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < temperaturas.length; i++){
            for(int j = 0; j < temperaturas[0].length; j++){

                if(i == 0){
                    System.out.println("Informe a temperatura minima do " + trimestres[j] + ":");
                } else {
                    System.out.println("Informe a temperatura maxima do " + trimestres[j] + ":");
                }
                temperaturas[i][j] = sc.nextDouble();

            }
        }
        double maior = temperaturas[1][0];
        
        for(int i = 0; i < temperaturas.length; i++){
            for(int j = 0; j < temperaturas[0].length; j++){

                if(i == 1 && temperaturas[i][j] > maior){
                    maior = temperaturas[i][j];
                }

            }
        }

        for(int j = 0; j < temperaturas[0].length; j++){

            double amplitude = temperaturas[1][j] - temperaturas[0][j];

            amplitude = Math.round(amplitude * 10.0) / 10.0;

            System.out.println("Amplitude do " + trimestres[j] + ": " + amplitude);

        }

        System.out.println("Maior temperatura maxima do ano: " + maior);

    }
}
