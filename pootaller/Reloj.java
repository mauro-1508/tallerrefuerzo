/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pootaller;

/**
 *
 * @author Asus
 */
public class Reloj {
    private int hora;
    private int minuto;
    private int segundo;

    public Reloj(int hora, int minuto, int segundo) {
        if (hora < 0 || hora > 23) hora = 0;
        if (minuto < 0 || minuto > 59) minuto = 0;
        if (segundo < 0 || segundo > 59) segundo = 0;
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
    }

    public void incrementarSegundo() {
        segundo++;
        if (segundo == 60) {
            segundo = 0;
            minuto++;
            if (minuto == 60) {
                minuto = 0;
                hora++;
                if (hora == 24) {
                    hora = 0;
                }
            }
        }
    }

    public String mostrarHora() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }

    public static void main(String[] args) throws InterruptedException {
        Reloj r = new Reloj(23, 59, 55);
        for (int i = 0; i < 10; i++) {
            System.out.println(r.mostrarHora());
            r.incrementarSegundo();
            Thread.sleep(1000);
        }
    }
}
