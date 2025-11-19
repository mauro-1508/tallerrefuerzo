/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pootaller;

/**
 *
 * @author Asus
 */
public class Personaje {
    private String nombre;
    private int vida;
    private int poder;

    public Personaje(String nombre, int vida, int poder) {
        this.nombre = nombre;
        this.vida = vida;
        this.poder = poder;
    }

    public void atacar(Personaje objetivo) {
        if (objetivo.vida <= 0) {
            System.out.println(objetivo.nombre + " ya está derrotado.");
            return;
        }
        System.out.println(nombre + " ataca a " + objetivo.nombre + " con poder " + poder);
        objetivo.vida -= poder;
        if (objetivo.vida < 0) objetivo.vida = 0;
        System.out.println("Vida de " + objetivo.nombre + ": " + objetivo.vida);
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public static void main(String[] args) {
        Personaje p1 = new Personaje("Guerrero", 100, 20);
        Personaje p2 = new Personaje("Mago", 80, 25);

        while (p1.estaVivo() && p2.estaVivo()) {
            p1.atacar(p2);
            if (!p2.estaVivo()) break;
            p2.atacar(p1);
        }

        System.out.println("Fin de la batalla.");
    }
}

