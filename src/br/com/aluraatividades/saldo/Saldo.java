package br.com.aluraatividades.saldo;

import java.math.BigDecimal;

public class Saldo {
    private double saldo;

    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void exibirSaldo(){
        System.out.println("Saldo Atual: R$" + saldo);
    }

    public double zerarSaldo(){
        saldo -= saldo;
        exibirSaldo();
        return 0;
    }
}
