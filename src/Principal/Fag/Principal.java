package Principal.Fag;

import Produto.Fag.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Produto> produtos = new ArrayList<>();

        // caixa
        int notas50 = 5, notas20 = 5, notas10 = 5;
        double saldoCaixa = (5 * 50) + (5 * 20) + (5 * 10);

        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n=== MENU LOJA ===");
            System.out.println("1. Cadastrar produto");
            System.out.println("2. Listar produtos");
            System.out.println("3. Realizar venda");
            System.out.println("4. Exibir saldo do caixa");
            System.out.println("5. Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do produto: ");
                    String nome = sc.nextLine();

                    boolean existe = false;
                    for (Produto p : produtos) {
                        if (p.getNome().equalsIgnoreCase(nome)) {
                            existe = true;
                            break;
                        }
                    }
                    if (existe) {
                        System.out.println("Produto já cadastrado!");
                        break;
                    }

                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();
                    System.out.print("Estoque inicial: ");
                    int estoque = sc.nextInt();

                    if (nome.isEmpty() || preco <= 0 || estoque < 0) {
                        System.out.println("Dados inválidos!");
                    } else {
                        produtos.add(new Produto(nome, preco, estoque));
                        System.out.println("Produto cadastrado com sucesso!");
                    }
                    break;

                case 2:
                    System.out.println("\nPRODUTOS CADASTRADOS:");
                    if (produtos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado.");
                    } else {
                        for (Produto p : produtos) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 3:
                    if (produtos.isEmpty()) {
                        System.out.println("Nenhum produto para vender!");
                        break;
                    }

                    System.out.print("Nome do produto: ");
                    String nomeVenda = sc.nextLine();
                    Produto produtoSelecionado = null;

                    for (Produto p : produtos) {
                        if (p.getNome().equalsIgnoreCase(nomeVenda)) {
                            produtoSelecionado = p;
                            break;
                        }
                    }

                    if (produtoSelecionado == null) {
                        System.out.println("Produto não encontrado!");
                        break;
                    }

                    System.out.print("Quantidade: ");
                    int qtd = sc.nextInt();
                    sc.nextLine();

                    if (qtd <= 0 || qtd > produtoSelecionado.getEstoque()) {
                        System.out.println("Estoque insuficiente!");
                        break;
                    }

                    double total = produtoSelecionado.getPreco() * qtd;
                    System.out.println("Total da compra: R$" + total);

                    System.out.print("Valor pago: ");
                    double pago = sc.nextDouble();

                    if (pago < total) {
                        System.out.println("Valor insuficiente!");
                        break;
                    }

                    double troco = pago - total;
                    System.out.println("Troco: R$" + troco);

                    // troco com menor n de notas
                    int trocoRestante = (int) troco;
                    int qtd50 = 0, qtd20 = 0, qtd10 = 0;

                    while (trocoRestante >= 50 && notas50 > 0) {
                        trocoRestante -= 50;
                        notas50--;
                        qtd50++;
                    }
                    while (trocoRestante >= 20 && notas20 > 0) {
                        trocoRestante -= 20;
                        notas20--;
                        qtd20++;
                    }
                    while (trocoRestante >= 10 && notas10 > 0) {
                        trocoRestante -= 10;
                        notas10--;
                        qtd10++;
                    }

                    if (trocoRestante > 0) {
                        System.out.println("Não há notas suficientes para o troco!");
                        
                        //notas retiradas
                        
                        notas50 += qtd50;
                        notas20 += qtd20;
                        notas10 += qtd10;
                    } else {
                        saldoCaixa += total;
                        produtoSelecionado.vender(qtd);
                        System.out.println("Venda realizada com sucesso!");
                        System.out.println("Notas usadas de troco:");
                        if (qtd50 > 0) System.out.println("R$50: " + qtd50);
                        if (qtd20 > 0) System.out.println("R$20: " + qtd20);
                        if (qtd10 > 0) System.out.println("R$10: " + qtd10);
                    }
                    break;

                case 4:
                    System.out.println("\n💰 SALDO DO CAIXA: R$" + saldoCaixa);
                    System.out.println("Notas R$50: " + notas50);
                    System.out.println("Notas R$20: " + notas20);
                    System.out.println("Notas R$10: " + notas10);
                    break;

                case 5:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
