
package ifspex;
import java.util.ArrayList;
import java.util.Random;

public class atv6 {
    public static void main(String[] args) {
        ArrayList<Integer> intersecao = new ArrayList<>();
        int[] VetorA = new int[8];
        int[] VetorB = new int[8];
        Random aleatorio = new Random();
        for(int i = 0; i < VetorA.length; i++){
            VetorA[i] = aleatorio.nextInt(20) + 1;
            VetorB[i] = aleatorio.nextInt(20) + 1;
        }
        for(int i = 0; i < VetorA.length; i++){
            for(int j = 0; j < VetorB.length; j++){

                if(VetorA[i] == VetorB[j] && !intersecao.contains(VetorA[i])){
                    intersecao.add(VetorA[i]);
                }

            }
        }
        intersecao.sort(null);
        System.out.print("O primeiro vetor contem: ");
        for(int i = 0; i < VetorA.length; i++){
            System.out.print(VetorA[i] + " ");
        }
        System.out.print("O segundo vetor contem: ");
        for(int i = 0; i < VetorB.length; i++){
            System.out.print(VetorB[i] + " ");
        }

        System.out.println("Numeros em comum: " + intersecao);

    }
}
