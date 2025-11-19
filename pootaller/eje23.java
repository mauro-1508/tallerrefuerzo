/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pootaller;

/**
 *
 * @author Asus
 */
import java.util.Random;
import java.util.Scanner;

public class eje23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Número de clientes: ");
        int n = sc.nextInt();

        int tiempoTotal = 0;

        System.out.println("Tiempos de atención (minutos):");
        for (int i = 1; i <= n; i++) {
            int tiempoAtencion = rand.nextInt(10) + 1; // 1 a 10 min
            tiempoTotal += tiempoAtencion;
            System.out.println("Cliente " + i + ": " + tiempoAtencion);
        }

        double promedio = (double) tiempoTotal / n;
        System.out.println("Tiempo total: " + tiempoTotal + " minutos");
        System.out.println("Tiempo promedio por cliente: " + promedio + " minutos");

        sc.close();
    }
}

