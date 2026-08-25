package br.com.aluraatividades.listadetarefas;

public class Lista {
    private boolean concluida;
    private String decricao;

    public void setConcluida(boolean concluida){
        this.concluida = concluida;
    }

    public boolean getConcluida(){
        return concluida;
    }

    public void setDecricao( String decricao){
        this.decricao = decricao;
    }

    public String getDecricao(){
        return decricao;
    }

    public String lista(String nome, boolean stat){
        String status;
        if(!stat){
            status = "Pendente";
        } else {
            status = "Feito";
        }
        System.out.println("Nome: " + nome + "; Status: " + status);
        return status;
    }

    @Override
    public String toString() {
        return lista(getDecricao(), getConcluida());
    }
}
