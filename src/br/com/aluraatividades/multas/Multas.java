package br.com.aluraatividades.multas;

public class Multas {
    private String titulo;
    private int dias;
    private double multa;

    public void setTitulo( String titulo){
        this.titulo = titulo;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setDias( int dias){
        this.dias = dias;
    }

    public double consultarMultas(){
        for(int i = 1; i <= dias; i++){
            multa += 2.50;
        }
        return multa;
    }

    public void exibirDetalhes(){
        System.out.println("Nome: " + titulo + ". Multa de atraso: " + consultarMultas());
    }
}
