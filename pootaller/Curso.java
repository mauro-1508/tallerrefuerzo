/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pootaller;

/**
 *
 * @author Asus
 */
import java.util.ArrayList;

public class Curso {
    private String nombre;
    private Docente docente;
    private ArrayList<EstudianteCurso> estudiantes = new ArrayList<>();

    public Curso(String nombre, Docente docente) {
        this.nombre = nombre;
        this.docente = docente;
    }

    public void agregarEstudiante(EstudianteCurso e) {
        estudiantes.add(e);
    }

    public void listarEstudiantes() {
        System.out.println("Curso: " + nombre + " - Docente: " + docente.getNombre());
        System.out.println("Estudiantes:");
        for (EstudianteCurso e : estudiantes) {
            System.out.println("- " + e.getNombre());
        }
    }

    public static void main(String[] args) {
        Docente d = new Docente("Carlos");
        Curso c = new Curso("POO", d);

        c.agregarEstudiante(new EstudianteCurso("Ana"));
        c.agregarEstudiante(new EstudianteCurso("Luis"));
        c.listarEstudiantes();
    }
}

class Docente {
    private String nombre;

    public Docente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
}

class EstudianteCurso {
    private String nombre;

    public EstudianteCurso(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
}
