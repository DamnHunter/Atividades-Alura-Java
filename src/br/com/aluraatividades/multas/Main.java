package br.com.aluraatividades.multas;

public class Main {
    public static void main(String[] args) {
        Multas multas = new Multas();
        multas.setDias(3);
        multas.setTitulo("Hipotese do Amor");
        multas.exibirDetalhes();
    }
}
