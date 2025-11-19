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
public class eje7 {
    public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
        double saldo = 0;
        int opcion;

        do {
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Saldo actual: " + saldo);
                    break;
                case 2:
                    System.out.print("Cantidad a depositar: ");
                    double dep = sc.nextDouble();
                    if (dep > 0) {
                        saldo += dep;
                        System.out.println("Depósito exitoso.");
                    } else {
                        System.out.println("Cantidad inválida.");
                    }
                    break;
                case 3:
                    System.out.print("Cantidad a retirar: ");
                    double ret = sc.nextDouble();
                    if (ret > 0 && ret <= saldo) {
                        saldo -= ret;
                        System.out.println("Retiro exitoso.");
                    } else {
                        System.out.println("Fondos insuficientes o cantidad inválida.");
                    }
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 4);

        sc.close();
    }
}
