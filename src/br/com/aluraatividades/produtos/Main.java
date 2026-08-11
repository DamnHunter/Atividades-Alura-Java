package br.com.aluraatividades.produtos;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Produtos produto = new Produtos();
        produto.setNome("PS5");
        produto.setValor(2400);
        produto.setQuantidade(5);
        produto.exibirInfos();
        System.out.println(produto.descontoValor(50));
    }
}