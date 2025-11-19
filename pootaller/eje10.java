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

public class eje10 {
    public static boolean esSegura(String pass) {
        if (pass.length() < 8) return false;

        boolean Mayus = false;
        boolean Minus = false;
        boolean Num = false;

        for (char c : pass.toCharArray()) {
            if (Character.isUpperCase(c)) Mayus = true;
            else if (Character.isLowerCase(c)) Minus = true;
            else if (Character.isDigit(c)) Num = true;
        }

        return Mayus && Minus && Num;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("meta una contraseña: ");
        String pass = sc.nextLine();

        if (esSegura(pass)) {
            System.out.println("Contraseña segura.");
        } else {
            System.out.println("Contraseña NO segura. Debe tener al menos 8 caracteres, mayúscula, minúscula y número.");
        }

        sc.close();
    }
}
