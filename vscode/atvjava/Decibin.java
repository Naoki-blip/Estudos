package vscode;

import java.util.Scanner;
public class Decibin {
    public static void main(String[] args) {
   Scanner ler = new Scanner(System.in);
   System.out.println("Informe um numero de base decimal para a transformar em base binaria: ");
   int num = ler.nextInt();
   String transf = Integer.toBinaryString(num);  
   System.out.println(transf);
   
   
   ler.close();
    }
}
