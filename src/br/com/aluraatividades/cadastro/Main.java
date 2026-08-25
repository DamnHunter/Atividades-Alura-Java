package br.com.aluraatividades.cadastro;

public class Main {
    public static void main(String[] args) {
        Cadastro julia = new Cadastro();
        julia.setNome("Julia");
        julia.setCargo("Pessoa Desenvolvedora Júnior");
        julia.setNivelAcesso(1);
        julia.atualizarFicha("Dev de Jogos", 2);

    }


}
