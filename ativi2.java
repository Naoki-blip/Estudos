import java.util.ArrayList;
import java.util.Scanner;

public class ativi2 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Integer> idades = new ArrayList<>();
        char R = 'S';
        int maior = 0, menor = 0, NumAtual = 0;
        double MediaIdades = 0;
        while (R == 'S' || R == 's') {
            System.out.println("Informe seu nome:");
            String nome = ler.nextLine();
            System.out.println("Informe sua idade:");
            int idade = ler.nextInt();
            if (idade > 0) {
                nomes.add(nome);
                idades.add(idade);
            } else {
                System.out.println("Idade inválida! Cadastro ignorado.");
            }
            System.out.println("Deseja continuar cadastrando informações?");
            System.out.println("S ou s para sim, qualquer outra coisa para não:");
            R = ler.next().charAt(0);
            ler.nextLine();
        }

        if (!idades.isEmpty()) {
            for (int i = 0; i < idades.size(); i++) { 
                if (idades.get(i) > idades.get(maior)) {
                    maior = i;
                }
                if (idades.get(i) < idades.get(menor)) {
                    menor = i;
                }
                NumAtual += idades.get(i);
            }
            MediaIdades = (double) NumAtual / idades.size();
            System.out.println("A maior idade informada foi: " + idades.get(maior) + " pelo usuario: " + nomes.get(maior));
            System.out.println("A menor idade informada foi: " + idades.get(menor) + " pelo usuario: " + nomes.get(menor));         
            System.out.println("A media das idades informadas foi: " + MediaIdades);
        } else {
            System.out.println("Nenhum cadastro válido foi realizado.");
        }
        
    }
}
