/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pootaller;
import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;
/**
 *
 * @author Asus
 */
public class eje6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Día de nacimiento: ");
        int dia = sc.nextInt();
        System.out.print("Mes de nacimiento: ");
        int mes = sc.nextInt();
        System.out.print("Año de nacimiento: ");
        int anio = sc.nextInt();

        LocalDate nacimiento = LocalDate.of(anio, mes, dia);
        LocalDate hoy = LocalDate.now();

        Period edad = Period.between(nacimiento, hoy);

        System.out.println("su edad es: " 
            + edad.getYears() + " años, " 
            + edad.getMonths() + " meses y " 
            + edad.getDays() + " días.");

        sc.close();
    }
}
