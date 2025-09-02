package org.example;

public class ContaBancaria {

    private double saldo;

    public ContaBancaria(double saldoInicial){
        this.saldo = saldoInicial;
    }

    public double getSaldo(){
        return saldo;
    }

    public void depositar(double valor){
        saldo += valor;
    }

    public void sacar(double valor){
        if(valor > saldo){
            throw new IllegalArgumentException("Saldo Insuficiente");
        }

        saldo -= valor;
    }
}
