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



}
