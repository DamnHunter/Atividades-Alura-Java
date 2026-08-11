package br.com.aluraatividades.livros;

public class Livro {
    private String titulo;
    private String autor;
    private int pagQuantidade;

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setAutor( String autor){
        this.autor = autor;
    }

    public String getAutor(){
        return autor;
    }

    public void setPagQuantidade(int pagQuantidade){
        this.pagQuantidade = pagQuantidade;
    }

    public int getPagQuantidade(){
        return pagQuantidade;
    }

    public void infoTecnicas(){
        System.out.println( titulo + " de " + autor + " com " +pagQuantidade + " páginas");
    }
}
