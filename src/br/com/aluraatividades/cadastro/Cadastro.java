package br.com.aluraatividades.cadastro;

public class Cadastro {
    private String nome;
    private String cargo;
    private int nivelAcesso;
    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return nome;
    }

    public void setCargo( String cargo){
        this.cargo = cargo;
    }

    public String getCargo(){
        return cargo;
    }

    public int getNivelAcesso(){
        return nivelAcesso;
    }

    public void setNivelAcesso( int nivelAcesso){
        this.nivelAcesso = nivelAcesso;
    }


    public void atualizarFicha(String cargoPessoa, int cargoNivel){
        System.out.println("--- Antes da atualização ---");
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Nível de acesso: " + nivelAcesso + "\n");

        cargo = cargoPessoa;
        nivelAcesso = cargoNivel;

        System.out.println("--- Depois da atualização ---");
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Nível de acesso: " + nivelAcesso + "\n");
    }

}
