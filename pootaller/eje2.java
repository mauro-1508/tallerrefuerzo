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
public class eje2{
    
    public static void main(String[] args) {
        Scanner nume = new Scanner(System.in);

        System.out.println("ingrese el n");
        int n = nume.nextInt();
       
        int a = 0, b = 1;
        for(int i=0; i<n; i++){
         System.out.println(a);
            int next = a + b; 
            a = b; 
            b = next; 
        }
        nume.close();
    }
 }

