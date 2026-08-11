package br.com.aluraatividades.media;

public class Main {
    public static void main(String[] args) {
        Notas felipe = new Notas();
        felipe.setNomeAluno("Felipe");
        felipe.setNota(7.5);
        felipe.setNota(8.3);
        felipe.setNota(0.4);
        System.out.println(felipe.boletim());
    }
}
