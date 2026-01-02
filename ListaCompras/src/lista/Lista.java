package lista;

import java.util.ArrayList;

public class Lista {

    ArrayList<Produto> produtos = new ArrayList<>();

    public void incluirProdutos(Produto produto) {
        produtos.add(produto);
    }

    public void emitirLista() {
        double totalGeral = 0;

        System.out.println("\n--- LISTA DE COMPRAS ---");

        for (Produto p : produtos) {
            double totalProduto = p.getTotal();
            totalGeral += totalProduto;

            System.out.println(
                "Produto: " + p.nome +
                " | Quantidade: " + p.quantidade +
                " | Total: R$ " + totalProduto
            );
        }

        System.out.println("------------------------");
        System.out.println("TOTAL DA LISTA: R$ " + totalGeral);
    }
}
