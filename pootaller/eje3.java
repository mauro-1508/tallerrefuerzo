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
public class eje3 {
    public static void main(String[] args) {
        Scanner scns = new Scanner (System.in);
        System.out.println("mete el numero de notas:");
        int a = scns.nextInt();
        
        int[] array = new int[a];
        System.out.println("meta " + a + " números:");
         
        for(int i=0; i<a; i++){
            System.out.print("meta el número " + (i + 1) + ": ");
          array[i] = scns.nextInt();
        }
        int sum = 0;
        for(int i = 0; i < a; i++){
           sum +=array[i];
        }
        int total = sum / (int)a;
        System.out.println("el promedio total es "+ total);
         scns.close();
    }
}
