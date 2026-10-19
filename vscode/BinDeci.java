package vscode;

import java.util.Scanner;

public class BinDeci {
    public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);
    System.out.println("Informe um numero de base Binaria pra transformar em base decimal: ");
    String num = ler.nextLine();
    int transf = Integer.parseInt(num , 2);    
    System.out.println(transf);       
    }
}
