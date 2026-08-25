package br.com.aluraatividades.carrinhodecompras;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
    double totalPedidos = 0;
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();
        produto1.setNome("Teclado");
        produto1.setPreco(120.0);
        produto1.setQuantidade(1);

        produto2.setNome("Sapato");
        produto2.setPreco(320.0);
        produto2.setQuantidade(2);

        List<Produto> carrinho = new ArrayList<>();
        carrinho.add(produto1);
        carrinho.add(produto2);

        for (Produto produto : carrinho) {
            totalPedidos += produto.calcularTotal();
        }

        System.out.println(totalPedidos);
    }
}
