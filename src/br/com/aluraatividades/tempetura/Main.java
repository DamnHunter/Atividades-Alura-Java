package br.com.aluraatividades.tempetura;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        Temperatura local = new Temperatura();
        local.setLocal(leitura.next());
        local.setTemperaturaAtual(leitura.nextDouble());
        local.statusLocal();
    }
}
