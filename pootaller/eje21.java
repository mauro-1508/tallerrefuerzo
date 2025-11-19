/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pootaller;

/**
 *
 * @author Asus
 */
import java.util.Scanner;

public class eje21 {
    public static int sumaDivisoresPropios(int n) {
        int suma = 1; // 1 siempre es divisor propio (si n > 1)
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) suma += i;
        }
        return n == 1 ? 0 : suma;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        int a = sc.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int b = sc.nextInt();

        int sumaA = sumaDivisoresPropios(a);
        int sumaB = sumaDivisoresPropios(b);

        if (sumaA == b && sumaB == a) {
            System.out.println(a + " y " + b + " son números amigos.");
        } else {
            System.out.println(a + " y " + b + " NO son números amigos.");
        }

        sc.close();
    }
}

