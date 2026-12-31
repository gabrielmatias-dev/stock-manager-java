package application;

import entities.Product;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        ArrayList<Product> products = new ArrayList<>();

        int option = -1;

        while (option != 0) {

            System.out.println();
            System.out.println("========== STOCK MANAGER ==========");
            System.out.println();
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Consultar estoque");
            System.out.println("4 - Remover produto");
            System.out.println("5 - Atualizar produto");
            System.out.println("0 - Sair");
            System.out.println();
            System.out.println("===================================");
            System.out.print("Escolha uma opcão: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1:
                    System.out.println("[INFO] Você selecionou a opção de cadastro de produtos.");

                    System.out.println();
                    System.out.print("Digite o nome do produto: ");
                    String name = sc.nextLine();

                    System.out.println();
                    System.out.print("Digite o preço do produto: ");
                    double price = sc.nextDouble();

                    if (price < 0) {
                        System.out.println();
                        System.out.println("[ERRO] O preço não pode ser negativo!");

                        while (price < 0) {
                            System.out.println();
                            System.out.print("Digite o preço novamente: ");
                            price = sc.nextDouble();
                        }
                    }
                    System.out.println();
                    System.out.print("Digite a quantidade em estoque: ");
                    int quantity = sc.nextInt();

                    if (quantity < 0) {
                        System.out.println();
                        System.out.println("[ERRO] A quantidade não pode ser negativa! ");

                        while (quantity < 0) {
                            System.out.println();
                            System.out.print("Digite a quantidade novamente: ");
                            quantity = sc.nextInt();
                        }
                    }
                    Product nomeDoObjeto = new Product(name, price, quantity);
                    products.add(nomeDoObjeto);
                    break;

                case 2:
                    System.out.println("[INFO] Você selecionou a listagem de produtos.");

                    if (products.size() == 0) {
                        System.out.println();
                        System.out.print("Nenhum produto cadastrado.");
                    } else {
                        for (Product product : products) {
                            System.out.println();
                            System.out.println("Nome: " + product.getName());
                            System.out.printf("Preço: R$ %.2f%n ", product.getPrice());
                            System.out.println("Quantidade: " + product.getQuantity());
                        }
                    }
                    break;

                case 3:
                    System.out.println("[INFO] Você selecionou a consulta de estoque.");

                    System.out.println();
                    System.out.print("Digite o nome do produto que deseja consultar: ");
                    String nameProduct = sc.nextLine();

                    boolean found = false;

                    for (Product product : products) {
                        if (product.getName().toLowerCase().contains(nameProduct.toLowerCase())) {
                            found = true;
                            System.out.println();
                            System.out.println("Nome: " + product.getName());
                            System.out.printf("Preço: R$ %.2f%n ", product.getPrice());
                            System.out.println("Quantidade: " + product.getQuantity());
                        }
                    }
                    if (!found) {
                        System.out.println();
                        System.out.println("Produto não encontrado.");
                    }
                    break;

                case 4:
                    System.out.println();
                    System.out.print("Digite o nome do produto que deseja remover: ");
                    String removedProduct = sc.nextLine();

                    boolean removed = products.removeIf(p -> p.getName().equalsIgnoreCase(removedProduct));

                    if (removed) {
                        System.out.println();
                        System.out.println("Produto removido com sucesso!");
                    } else {
                        System.out.println();
                        System.out.println("Produto não encontrado!");
                    }
                    break;

                case 5:
                    System.out.println();
                    System.out.print("Qual produto você deseja atualizar? ");
                    String updateProduct = sc.nextLine();

                    found = false;

                    for (Product product : products) {
                        if (product.getName().equalsIgnoreCase(updateProduct)) {
                            found = true;
                            System.out.print("Digite o novo preço: ");
                            double newPrice = sc.nextDouble();

                            if (newPrice < 0) {
                                System.out.println();
                                System.out.println("[ERRO] O preço não pode ser negativo.");

                                while (newPrice < 0) {
                                    System.out.println();
                                    System.out.print("Digite o preço novamente:");
                                    newPrice = sc.nextDouble();
                                }
                            }
                            product.setPrice(newPrice);


                            System.out.println();
                            System.out.print("Digite a nova quantidade: ");
                            int newQuantity = sc.nextInt();

                            if (newQuantity < 0) {
                                System.out.println();
                                System.out.println("[ERRO] A quantidade não pode ser negativa.");

                                while (newQuantity < 0) {
                                    System.out.print("Digite a quantidade novamente: ");
                                    newQuantity = sc.nextInt();
                                }
                            }

                            product.setQuantity(newQuantity);

                            System.out.println("Produto atualizado com sucesso!");
                        }
                    }

                    if (!found) {
                        System.out.println();
                        System.out.println("Produto não encontrado");
                    }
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