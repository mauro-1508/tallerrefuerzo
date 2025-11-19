/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pootaller;

/**
 *
 * @author Asus
 */
public class Bancaria {
    private String titular;
    private String numeroCuenta;
    private double saldo;

    public Bancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = Math.max(saldoInicial, 0);
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
        }
    }

    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
        } else {
            System.out.println("Retiro inválido. Fondos insuficientes.");
        }
    }

    public void mostrarSaldo() {
        System.out.println("Saldo de " + titular + ": " + saldo);
    }

    public static void main(String[] args) {
        Bancaria c = new Bancaria("Ana", "001", 1000);
        c.depositar(500);
        c.retirar(300);
        c.mostrarSaldo();
    }
}

