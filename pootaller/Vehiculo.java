/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pootaller;

/**
 *
 * @author Asus
 */
public class Vehiculo {
    private String marca;
    private String modelo;
    private int velocidad;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = 0;
    }

    public void acelerar(int incremento) {
        velocidad += incremento;
    }

    public void frenar(int decremento) {
        velocidad -= decremento;
        if (velocidad < 0) velocidad = 0;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public static void main(String[] args) {
        Vehiculo v = new Vehiculo("Toyota", "4X4");
        v.acelerar(50);
        System.out.println("Velocidad: " + v.getVelocidad());
        v.frenar(20);
        System.out.println("Velocidad: " + v.getVelocidad());
    }
}
