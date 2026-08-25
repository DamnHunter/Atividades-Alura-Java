package br.com.aluraatividades.media;

import java.util.ArrayList;

public class Notas {
    private String nomeAluno;
    private ArrayList<Double> nota = new ArrayList<Double>();
    private double media;

    public double getMedia(){
        return media;
    }

    public void setNomeAluno ( String nomeAluno){
        this.nomeAluno = nomeAluno;
    }

    public String getNomeAluno(){
        return nomeAluno;
    }

    public ArrayList<Double> getNota(){
        return nota;
    }

    public void setNota( double nota){
        this.nota.add(nota);
    }

    public double media( ArrayList<Double> nota){
        for (Double aDouble : nota) {
            media += aDouble;
        }
        return media / nota.size();
    }

    public float boletim(){
        double medias = media(nota);
        System.out.println("Nome do aluno: " + nomeAluno);
        for (int i = 0; i < nota.size(); i++) {
            System.out.println("nota" + (i+1) + ": " + nota.get(i));
        }
        System.out.println("Média final igual a: " + medias);

        if( medias < 6){
            System.out.println("Infelizmente fora reprovado!");
        } else {
            System.out.println("Parábens, você passou!");
        }

        return 0;
    }
}
