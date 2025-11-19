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
public class eje8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cuántos números vas a meter ");
        int n = sc.nextInt();

        int max, min;

        System.out.print("Número 1: ");
        int num = sc.nextInt();
        max = num;
        min = num;

        for (int i = 2; i <= n; i++) {
            System.out.print("Número " + i + ": ");
            num = sc.nextInt();

            if (num > max) max = num;
            if (num < min) min = num;
        }

        System.out.println("Máximo: " + max);
        System.out.println("Mínimo: " + min);

        sc.close();
    }
}

