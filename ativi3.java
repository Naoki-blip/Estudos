import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ativi3 {
    public static void main(String[] args) {
        ArrayList<String> cidades = new ArrayList<>(Arrays.asList("São Paulo", "Santos", "Ribeirão Preto", "Mirassol", "Campinas"));
        ArrayList<String> historico = new ArrayList<>();
        Scanner ler = new Scanner(System.in);

        int Resposta = 0;
        String AddCidade, TrocaCidade, CidadeTrocada, ExcluiCidade;

        while (Resposta != 4) {
            System.out.println("\n--------------------- Informe o Numero da operação que deseja acessar: -----------");
            System.out.println("Lista atual: " + cidades);
            System.out.println("----- 1 : Adicionar cidade");
            System.out.println("---- 2 : Alterar cidade (Indice ou nome)");
            System.out.println("---- 3 : Excluir cidade (Indice ou nome)");
            System.out.println("---- 4 : Encerrar programa :");

            try {
                Resposta = Integer.parseInt(ler.nextLine().trim());
            } catch (NumberFormatException e) {
                Resposta = 0;
            }

            if (Resposta == 1) {
                System.out.println("Qual cidade gostaria de adicionar? :");
                AddCidade = ler.nextLine().trim();
                cidades.add(AddCidade);
                historico.add("Cidade adicionada: " + AddCidade);
                System.out.println("Cidade adicionada: " + AddCidade);
            } 
            else if (Resposta == 2) {
                System.out.println("Qual cidade deseja trocar? (Indice ou nome!!)");
                CidadeTrocada = ler.nextLine().trim();

                int index = -1;
                try {
                    int idx = Integer.parseInt(CidadeTrocada);
                    if (idx >= 0 && idx < cidades.size()) {
                        index = idx;
                    }
                } catch (NumberFormatException e) {
                    for (int i = 0; i < cidades.size(); i++) {
                        if (cidades.get(i).equalsIgnoreCase(CidadeTrocada)) {
                            index = i;
                            break;
                        }
                    }
                }

                if (index != -1) {
                    String nomeAntigo = cidades.get(index);
                    System.out.println("Qual cidade deseja adicionar no lugar de " + nomeAntigo + "? :");
                    TrocaCidade = ler.nextLine().trim();

                    cidades.set(index, TrocaCidade);
                    historico.add("Alterada: " + nomeAntigo + " para " + TrocaCidade);
                    System.out.println("Alteração realizada com sucesso!");
                } else {
                    System.out.println("Aviso: Cidade ou índice não encontrado!");
                }
            } 
            else if (Resposta == 3) {
                System.out.println("Informe qual cidade deseja excluir: (Indice ou nome)");
                ExcluiCidade = ler.nextLine().trim();

                int index = -1;
                try {
                    int idx = Integer.parseInt(ExcluiCidade);
                    if (idx >= 0 && idx < cidades.size()) {
                        index = idx;
                    }
                } catch (NumberFormatException e) {
                    for (int i = 0; i < cidades.size(); i++) {
                        if (cidades.get(i).equalsIgnoreCase(ExcluiCidade)) {
                            index = i;
                            break;
                        }
                    }
                }

                if (index != -1) {
                    String cidadeRemovida = cidades.remove(index);
                    historico.add("Cidade Excluida: " + cidadeRemovida);
                    System.out.println("Cidade removida: " + cidadeRemovida);
                } else {
                    System.out.println("Aviso: Cidade ou índice não encontrado!");
                }
            } 
            else if (Resposta == 4) {
                System.out.println("Sistema encerrado!!");
            } 
            else {
                System.out.println("Informe uma opção válida!!!!");
            }
        }

        System.out.println("------- Historico -------");
        if (historico.isEmpty()) {
            System.out.println("Nenhuma operação realizada.");
        } else {
            for (String item : historico) {
                System.out.println(item);
            }
        }

        System.out.println("Lista atualizada de cidades: ");
        System.out.println(cidades);
    }
}
