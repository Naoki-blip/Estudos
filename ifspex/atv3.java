
package ifspex;

import java.util.Scanner;

public class atv3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String codigo;
        int maiuscula = 0, minuscula = 0, digitos = 0;

        System.out.println("Digite sua senha de login: ");
        codigo = sc.nextLine();

        codigo = codigo.trim();

        if (!codigo.isEmpty()) {

            char[] letras = codigo.toCharArray();

            for (int i = 0; i < letras.length; i++) {
                if (Character.isUpperCase(letras[i])) {
                    maiuscula++;
                } else if (Character.isLowerCase(letras[i])) {
                    minuscula++;
                } else if (Character.isDigit(letras[i])) {
                    digitos++;
                }
            }

            System.out.println("A frase digitada foi: " + codigo);

            String[] partes = codigo.split("-");

            System.out.println("Partes do codigo:");
            for (int i = 0; i < partes.length; i++) {
                System.out.println(partes[i]);
            }
            System.out.println("A quantidade de letras maiusculas na frase é: " + maiuscula);
            System.out.println("A quantidade de letras minusculas na frase é: " + minuscula);
            System.out.println("A quantidade de digitos na frase é: " + digitos);

        } else {
            System.out.println("Digite algo !!");
        }
    }
}
