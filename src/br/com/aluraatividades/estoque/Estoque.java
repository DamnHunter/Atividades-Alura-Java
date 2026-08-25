package br.com.aluraatividades.estoque;

public class Estoque {
    private String nome;
    private int quant;

    public void setNome( String nome){
        this.nome = nome;
    }

    public String getNome () {
        return nome;
    }

    public void setQuant( int quant){
        this.quant = quant;
    }

    public int getQuant(){
        return quant;
    }

    public void vender( int quantidade){
        if(quantidade > quant){
            System.out.println("Estoque Indisponível");
        } else{
            quant -= quantidade;
            System.out.println("Venda realizada, estoque disponível: " + quant);
        }
    }
}
