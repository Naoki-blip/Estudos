import java.util.ArrayList;
import java.util.Random;
 public class ativi1{
    public static void main(String[] args) {
        ArrayList<Integer> num1 = new ArrayList<>();
        ArrayList<Integer> num2 = new ArrayList<>();
        ArrayList<Integer> soma = new ArrayList<>();
        Random aleatorio = new Random();
       for (int i = 0 ; i < 10; i++) {
         num1.add(aleatorio.nextInt(10)+1);
       }
         for (int i = 0 ; i < 10; i++) {
         num2.add(aleatorio.nextInt(10)+1);
       }
       System.out.println("Os numero sorteados na primeira lista foram: " + num1);
       System.out.println("Os numeros sorteados na segunda lista foram: " + num2);
       
      for(int i = 0; i < num1.size() ;i++){
        soma.add(num1.get(i) + num2.get(i));
    }
    System.out.println("A soma dos numeros das duas listas foram: " + soma);
  }
}