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

public class eje24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabraSecreta = "JAVA";
        char[] estado = new char[palabraSecreta.length()];
        for (int i = 0; i < estado.length; i++) {
            estado[i] = '_';
        }

        int intentos = 6;
        boolean gano = false;

        while (intentos > 0 && !gano) {
            System.out.println("Palabra: " + String.valueOf(estado));
            System.out.println("Intentos restantes: " + intentos);
            System.out.print("Ingresa una letra: ");
            char letra = Character.toUpperCase(sc.next().charAt(0));

            boolean acerto = false;
            for (int i = 0; i < palabraSecreta.length(); i++) {
                if (palabraSecreta.charAt(i) == letra && estado[i] == '_') {
                    estado[i] = letra;
                    acerto = true;
                }
            }

            if (!acerto) {
                intentos--;
                System.out.println("Letra incorrecta.");
            }

            if (String.valueOf(estado).equals(palabraSecreta)) {
                gano = true;
            }
        }

        if (gano) {
            System.out.println("¡Ganaste! La palabra era: " + palabraSecreta);
        } else {
            System.out.println("Perdiste. La palabra era: " + palabraSecreta);
        }

        sc.close();
    }
}
