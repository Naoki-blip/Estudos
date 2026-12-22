package Projetos;

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaCadastro {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        ArrayList<String> Estoque = new ArrayList<>();
        ArrayList<Integer> Preco = new ArrayList<>();
        ArrayList<Integer> Quantidade = new ArrayList<>();
        int Resposta = 1,index = 0, soma, Soma, valid = 0, Mindex = 0;
        String Validacao;
        
        while(Resposta != 0){
            System.out.println("Bem Vindo /a !!");
            System.out.println("O programa cadastra e verifica informações dos produtos !!");
            System.out.println("Informe qual opção deseja selecionar: ");
            System.out.println(" 1 ---- Cadastro de produtos ");
            System.out.println(" 2 ---- Consulta do Cadastro do produto ");
            System.out.println(" 3 ---- Mudar informaçoes do produto ");
            System.out.println(" 4 ---- Registrar Venda ");
            System.out.println(" 5 ---- Verificar Estoque Baixo ");
            System.out.println(" 6 ---- Relatório Financeiro ");
            System.out.println(" 0 ---- ENCERRAR PROGRAMA ");
            Resposta = ler.nextInt();
            ler.nextLine();
            switch (Resposta) {
                case 0:
                    System.out.println("Programa encerrado !!");
                    break;
                case 1:

                System.out.println("Cadastrar produto !!");
                System.out.println("Informe o nome do produto: ");
                Validacao = ler.nextLine();
                Estoque.add(Validacao);
                System.out.println("Informe o preço do Produto: ");
                Preco.add(ler.nextInt());
                ler.nextLine();
                System.out.println("Informe a quantidade de estoque do produto: ");
                Quantidade.add(ler.nextInt());
                ler.nextLine();
                if(Estoque.contains(Validacao)){

                }
                    break;
                case 2:
                        System.out.println("Consultar Produtos !!");
                        System.out.println("Informe o nome do produto pra consultar: ");
                        Validacao = ler.nextLine();
                         for(int i = 0 ; i < Estoque.size() ; i++){
                            String comparacao = Estoque.get(i);
                            if( comparacao.equalsIgnoreCase(Validacao)){
                               index = i;
                                System.out.println("Nome: " + Estoque.get(index));
                                System.out.println("Preço: " + Preco.get(index));
                                System.out.println("Quantidade em estoque: " + Quantidade.get(index));
                            }
                            else{
                                System.out.println("Produto não encontrado!! ");
                            }
                        }
                    break;
                case 3:
                    System.out.println("Mudar informações !!");
                    System.out.println("Informe qual produto Deseja mudar as informações: " );
                    Validacao = ler.nextLine();
                    for(int i = 0 ; i < Estoque.size() ; i++){
                            String comparacao = Estoque.get(i);
                            if( comparacao.equalsIgnoreCase(Validacao)){
                               index = i ;
                               System.out.println("Produto encontrado !");
                                System.out.println("Nome: " + Estoque.get(index));
                                System.out.println("Preço: " + Preco.get(index));
                                System.out.println("Quantidade em estoque: " + Quantidade.get(index));
                                System.out.println("  ");
                                System.out.println("Qual informação deseja mudar? ");
                                System.out.println(" Nome ");
                                System.out.println(" Preço ");
                                System.out.println(" Estoque ");
                                String Alteracao = ler.nextLine();
                                if(Alteracao.equalsIgnoreCase("Nome")){
                                    System.out.println("Qual nome deseja colocar? ");
                                    String mudar = ler.nextLine();
                                    Estoque.set(index, mudar);
                                }
                                else if (Alteracao.equalsIgnoreCase("Preço")){
                                    System.out.println("Qual preço deseja colocar? ");
                                    int mudePreço = ler.nextInt();
                                    Preco.set(index, mudePreço);
                                }
                                else if (Alteracao.equalsIgnoreCase("Estoque")){
                                    System.out.println("Qual quantia em estoque deseja colocar? ");
                                    int Quant = ler.nextInt();
                                    ler.nextLine();
                                    Quantidade.set(index, Quant);
                                }
                                else{
                                    System.out.println("Opção inválida !!!!");
                                }
                            }
                            else{
                            System.out.println("Produto não encontrado !!!");
                            }
                        }

                    break;
                case 4:
                        System.out.println("Registrar Vendas !!");
                        System.out.println("Qual produto foi vendido? ");
                        Validacao = ler.nextLine();
                          for(int i = 0 ; i < Estoque.size() ; i++){
                            String comparacao = Estoque.get(i);
                            if( comparacao.equalsIgnoreCase(Validacao)){
                               index = i ;
                               System.out.println("Produto encontrado !");
                                System.out.println("Nome: " + Estoque.get(index));
                                System.out.println("Preço: " + Preco.get(index));
                                System.out.println("Quantidade em estoque: " + Quantidade.get(index));
                                System.out.println("  ");
                                System.out.println("Quantas unidades foram vendidas? ");
                                int quant = ler.nextInt();
                                ler.nextLine();
                                int atual = Quantidade.get(index);
                                if(atual >= quant){
                                    int PosVenda = atual - quant ;
                                    Quantidade.set(index, PosVenda);
                                    int totalVenda = Preco.get(index) * quant ;
                                    System.out.println("O restante no estoque é: " + PosVenda);
                                    System.out.println("O lucro total da venda é : " + totalVenda);
                                }
                                else{
                                    System.out.println("Erro ! Venda excede a quantia em estoque !!");
                                }
                                }
                                else{
                                    System.out.println("Produto não encontrado !! ");
                                }
                            }

                    break;
                case 5:     
                                Mindex = 0;
                                System.out.println("Verificar estoque baixo !! ");
                            for(int i = 0 ; i < Quantidade.size() ; i++){
                                if(Quantidade.get(i) < Quantidade.get(Mindex)){
                                    Mindex = i ;
                                }
                                 int quant = Quantidade.get(i);
                                if(quant <= 5){
                                    System.out.println("Nome: " + Estoque.get(i));
                                System.out.println("Quantidade em estoque: " + Quantidade.get(i));
                                    System.out.println("ESTOQUE BAIXO !!!  5 OU MENOS UNIDADES !!!! ");
                                }
                            }
                            System.out.println("O produto com menor estoque foi: " + Estoque.get(Mindex));
                            System.out.println("Contendo apenas: " + Quantidade.get(Mindex) + " Produtos");

                    break;
                case 6:
                        System.out.println("Relatório Financeiro !!! ");
                        soma = 0 ;
                        Soma= 0 ;
                        valid = 0;
                        index = 0 ;
                        for(int i = 0 ; i < Preco.size() ; i++){
                            int price = Preco.get(i);
                           int  quant = Quantidade.get(i);
                             soma = soma + (price * quant);
                            Soma = Soma + quant ;
                                 if(Preco.get(i) > valid){
                                valid = Preco.get(i);
                                index = i ;
                            }           
                        }
                         System.out.println("O preço total do estoque é: " + soma);
                        System.out.println("A quantidade total de produtos é: " + Soma);
                        System.out.println("O produto com maior preço é: " + Estoque.get(index));
                    break;
                default:
                    System.out.println("Informe uma opção Válida !!! ");
                    break;
            }
            if(Resposta == 0){
                break;
            }
            System.out.println("Deseja encerrar o programa? ");
            System.out.println(" 0 --- encerrar ");
            System.out.println("Outros Números --- continuar ");
            Resposta = ler.nextInt();
            ler.nextLine();

        }
    }      
}

