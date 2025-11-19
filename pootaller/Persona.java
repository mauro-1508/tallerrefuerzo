/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pootaller;

/**
 *
 * @author Asus
 */
public class Persona {
    private String nombre;
    private int edad;
    private String documento;

    public Persona(String nombre, int edad, String documento) {
        this.nombre = nombre;
        this.edad = edad;
        this.documento = documento;
    }

    public boolean esMayorDeEdad() {
        return edad >= 18;
    }

    public String getNombre() {
        return nombre;
    }

    public static void main(String[] args) {
        Persona p = new Persona("Juana", 20, "123456789");
        System.out.println(p.getNombre() + " es mayor de edad? " + p.esMayorDeEdad());
    }
}
