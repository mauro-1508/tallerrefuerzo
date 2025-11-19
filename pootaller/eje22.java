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

public class eje22 {
    public static long caminos(int n, int m) {
        long[][] dp = new long[n][m];
        // Primera fila y primera columna con 1 camino
        for (int i = 0; i < n; i++) dp[i][0] = 1;
        for (int j = 0; j < m; j++) dp[0][j] = 1;

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[n - 1][m - 1];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tamaño N (filas): ");
        int n = sc.nextInt();
        System.out.print("Tamaño M (columnas): ");
        int m = sc.nextInt();

        System.out.println("Caminos posibles: " + caminos(n, m));

        sc.close();
    }
}

