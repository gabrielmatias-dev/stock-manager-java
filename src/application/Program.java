package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int option = -1;

         while (option != 0) {


             System.out.println();
             System.out.println("========== STOCK MANAGER ==========");
             System.out.println();
             System.out.println("1 - Cadastrar produto");
             System.out.println("2 - Listar produtos");
             System.out.println("3 - Consultar estoque");
             System.out.println("0 - Sair");
             System.out.println();
             System.out.println("===================================");
             System.out.print("Escolha uma opcao: ");
             option = sc.nextInt();

             switch (option) {

                 case 1:
                     System.out.println("[INFO] Você selecionou a opção de cadastro de produtos.");
                     break;

                 case 2:
                     System.out.println("[INFO] Você selecionou a listagem de produtos.");
                     break;

                 case 3:
                     System.out.println("[INFO] Você selecionou a consulta de estoque.");
                     break;

                 case 0:
                     System.out.println("[INFO] Encerrando o Stock Manager...");
                     break;

                 default:
                     System.out.println("[AVISO] Opção inválida! Tente novamente.");
                     break;
             }

         }

         sc.close();
    }
}