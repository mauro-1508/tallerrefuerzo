/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pootaller;

/**
 *
 * @author Asus
 */
public class Estudiante {
    private String nombre;
    private String programa;
    private double[] calificaciones;

    public Estudiante(String nombre, String programa, double[] calificaciones) {
        this.nombre = nombre;
        this.programa = programa;
        this.calificaciones = calificaciones;
    }

    public double calcularPromedio() {
        double suma = 0;
        for (double nota : calificaciones) {
            suma += nota;
        }
        return calificaciones.length > 0 ? suma / calificaciones.length : 0;
    }

    public boolean aprobo() {
        return calcularPromedio() >= 3.0;
    }

    public static void main(String[] args) {
        double[] notas = {3.5, 4.0, 2.8};
        Estudiante e = new Estudiante("Luis", "Ingeniería", notas);
        System.out.println("Promedio: " + e.calcularPromedio());
        System.out.println("¿Aprobó? " + e.aprobo());
    }
}

