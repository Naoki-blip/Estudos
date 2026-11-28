package ifspex;

import java.util.Scanner;

public class atv1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a, b, c,base, altura, area, perimetro;
        int opcao;
        char continuar;
        do {
            System.out.print("Digite o lado A: ");
            a = sc.nextDouble();
            System.out.print("Digite o lado B: ");
            b = sc.nextDouble();
            System.out.print("Digite o lado C: ");
            c = sc.nextDouble();

            if (a <= 0 || b <= 0 || c <= 0 || a >= b + c || b >= a + c || c >= a + b) {
                System.out.println("Erro! Os lados nao formam um triangulo.");
            }

            if (a == b && b == c) {
                System.out.println("Triangulo Equilatero");

            } else if (a == b || a == c || b == c) {
                System.out.println("Triangulo Isosceles");

            } else {
                System.out.println("Triangulo Escaleno");
            }

            System.out.println("O que deseja calcular?");
            System.out.println("1 - Perimetro");
            System.out.println("2 - Area");
            System.out.print("Opcao: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    perimetro = a + b + c;
                    System.out.println("Perimetro: " + perimetro);
                    break;
                case 2:
                    System.out.print("Digite a base: ");
                    base = sc.nextDouble();
                    System.out.print("Digite a altura: ");
                    altura = sc.nextDouble();
                    area = base * altura / 2;
                    System.out.println("Area: " + area);
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

            System.out.print("Deseja continuar? (s/n): ");
            continuar = sc.next().charAt(0);
        } while (continuar == 's' || continuar == 'S');
    }
}
