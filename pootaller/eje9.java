/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pootaller;
import java.util.Scanner;

/**
 *
 * @author Asus
 */

public class eje9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("meta una oración:");
        String oracion = sc.nextLine().trim();

        if (oracion.isEmpty()) {
            System.out.println("No meta palabras.");
            sc.close();
            return;
        }

        String[] palabras = oracion.split("\\s+");
        int cantidad = palabras.length;
        int sumaLongitudes = 0;

        for (String p : palabras) {
            sumaLongitudes += p.length();
        }

        double promedio = (double) sumaLongitudes / cantidad;

        System.out.println("Cantidad de palabras: " + cantidad);
        System.out.println("Longitud promedio: " + promedio);

        sc.close();
    }
}
