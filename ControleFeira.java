import java.util.ArrayList;
import java.util.Scanner;

public class ControleFeira {
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<>();
        Scanner ler = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.print("Informe um item para adicionar à lista: ");
            String item = ler.nextLine().trim().toUpperCase();
            lista.add(item);
        }

        if (lista.contains("TOMATE")) {
            System.out.println("A posição do item tomate na lista é: " + lista.indexOf("TOMATE"));
        }

        lista.set(1, "BRÓCOLIS");
        lista.remove(4);
        lista.sort(null);

        System.out.println("Lista final ordenada: " + lista);
        
    }
}
