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
public class eje4 {
    public static void main(String[] args) {
        Scanner scns = new Scanner(System.in);

        System.out.print("meta un numero para la tabla; ");
        int n = scns.nextInt();

        System.out.println("Tabla de multiplicar de " + n + ":");
        for (int i = 1; i <= 10; i++) {
            int res = n * i;
            System.out.printf("%4d x %3d = %4d%n", n, i, res);
        }

        scns.close();
    }
    }

