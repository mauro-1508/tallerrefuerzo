/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pootaller;
import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author Asus
 */
public class eje5 {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(50) + 1;
        int intento;

        System.out.println("Adivina el número entre 1 y 50");

        do {
            System.out.print("Ingresa tu intento: ");
            intento = sc.nextInt();

            if (intento < numeroSecreto) {
                System.out.println("Más alto");
            } else if (intento > numeroSecreto) {
                System.out.println("Más bajo");
            } else {
                System.out.println(" El número era " + numeroSecreto);
            }
        } while (intento != numeroSecreto);

        sc.close();
    }
}
