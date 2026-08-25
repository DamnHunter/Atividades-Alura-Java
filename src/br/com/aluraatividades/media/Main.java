package br.com.aluraatividades.media;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        Notas aluno = new Notas();
        System.out.println("Coloque o nome do aluno:");
        aluno.setNomeAluno(leitura.next());
        System.out.println("Coloque as notas e faça o calculo da média ao enviar o número 0");
        double nota = leitura.nextDouble();
        while( leitura.nextDouble() != 0){
            aluno.setNota(leitura.nextDouble());
        }
        System.out.println(aluno.boletim());
    }
}
