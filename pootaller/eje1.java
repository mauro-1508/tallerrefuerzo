/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pootaller;
import java.util.Scanner;

public class eje1 {

    public static boolean esPrimo(int num) {
        if (num <= 1) {
            return false; 
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false; 
            }
        }
        return true; 
    }

    public static void main(String[] args) {
        Scanner scns = new Scanner(System.in);

        System.out.println("el número inicial es :");
        int numone = scns.nextInt();
        
        System.out.println("el número final es:");
        int numtwo = scns.nextInt();

        if (numone > numtwo) {
            for (int i = numtwo; i <= numone; i++) {
                if (esPrimo(i)) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("el primer número debe ser mayor que el segundo.");
        }
        scns.close();
    }
}
