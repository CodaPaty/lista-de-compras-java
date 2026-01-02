package lista;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Lista lista = new Lista();

        String continuar;

        do {
            System.out.print("Nome do produto: ");
            String nome = sc.nextLine();

            System.out.print("Quantidade: ");
            int quantidade = sc.nextInt();

            System.out.print("Preço unitário: ");
            double preco = sc.nextDouble();
            sc.nextLine(); // limpar buffer

            Produto produto = new Produto(nome, quantidade, preco);
            lista.incluirProdutos(produto); // ✔ nome correto do método

            System.out.print("Deseja adicionar outro produto? (s/n): ");
            continuar = sc.nextLine();

        } while (continuar.equalsIgnoreCase("s"));

        lista.emitirLista();
        sc.close();
    }
}
