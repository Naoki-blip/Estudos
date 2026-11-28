package ifspex;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class atv7 {
    public static void main(String[] args) {

        ArrayList<String> catalogo = new ArrayList<>
        (List.of("Teclado", "Mouse", "Monitor", "Webcam", "Headset", "Cadeira"));
        catalogo.add(0, "MousePad");
        catalogo.add("Microfone");
        System.out.println("O estado atual da lista é: " + catalogo);
        catalogo.set(3, "Monitor Ultrawide");
        System.out.println("O estado atual da lista é: " + catalogo);
        catalogo.removeIf(item -> item.startsWith("M"));
        System.out.println("O estado atual da lista é: " + catalogo);
        catalogo.replaceAll(item -> item.toUpperCase());
        System.out.println("O estado atual da lista é: " + catalogo);
        catalogo.sort(Comparator.comparingInt(String::length));
        catalogo.forEach(item -> System.out.println("Os elementos finais da lista são: " + item));
    }
}