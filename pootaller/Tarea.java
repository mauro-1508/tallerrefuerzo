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

public class Tarea {
    private String nombre;
    private String prioridad; 
    private boolean completada;

    public Tarea(String nombre, String prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.completada = false;
    }

    public String getNombre() { return nombre; }
    public String getPrioridad() { return prioridad; }
    public boolean isCompletada() { return completada; }

    public void completar() {
        this.completada = true;
    }
}

class Planificador {
    private ArrayList<Tarea> tareas = new ArrayList<>();

    public void agregarTarea(Tarea t) {
        tareas.add(t);
    }

    public void completarTarea(String nombre) {
        for (Tarea t : tareas) {
            if (t.getNombre().equalsIgnoreCase(nombre)) {
                t.completar();
                System.out.println("Tarea completada: " + nombre);
                return;
            }
        }
        System.out.println("Tarea no encontrada: " + nombre);
    }

    public void listarPendientes() {
        System.out.println("Tareas pendientes:");
        for (Tarea t : tareas) {
            if (!t.isCompletada()) {
                System.out.println("- " + t.getNombre() + " (" + t.getPrioridad() + ")");
            }
        }
    }

    public void listarCompletadas() {
        System.out.println("Tareas completadas:");
        for (Tarea t : tareas) {
            if (t.isCompletada()) {
                System.out.println("- " + t.getNombre());
            }
        }
    }

    public static void main(String[] args) {
        Planificador p = new Planificador();
        p.agregarTarea(new Tarea("Estudiar POO", "Alta"));
        p.agregarTarea(new Tarea("Hacer ejercicio", "Media"));

        p.listarPendientes();
        p.completarTarea("Estudiar POO");
        p.listarPendientes();
        p.listarCompletadas();
    }
}

