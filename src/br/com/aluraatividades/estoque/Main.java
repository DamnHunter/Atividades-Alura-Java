package br.com.aluraatividades.estoque;

public class Main {
    public static void main(String[] args) {
        Estoque sapato = new Estoque();
        sapato.setNome("Sapato");
        sapato.setQuant(10);

        sapato.vender(3);
        sapato.vender(8);
    }
}
