package br.com.aluraatividades.produtos;

public class Produtos {
    private String nome;
    private double valor;
    private int quantidade;

    public String getNome(){
        return nome;
    }

    public void setNome (String nome){
        this.nome = nome;
    }

    public double getValor (){
        return valor;
    }

    public void setValor(double valor){
        this.valor = valor;
    }

    public int getQuantidade(){
        return quantidade;
    }

    public void setQuantidade(int quantidade){
        this.quantidade = quantidade;
    }

    public void exibirInfos(){
        System.out.println(nome + "," + valor + "," + quantidade);
    }

    public double descontoValor (double desconto){
        valor -= (valor * (desconto / 100));
        return valor;
    }

}


