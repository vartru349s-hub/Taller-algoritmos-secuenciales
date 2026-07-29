/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyec01;

/**
 *
 * @author SERGIO DAVID VARGAS
 */
// ============================================================
// EJERCICIO 12 - Mostrar solo los numeros pares entre 1 y 200
// ============================================================

public class proyec12 {

    public static void main(String[] args) {

        System.out.println("----- NUMEROS PARES ENTRE 1 Y 200 -----");

        for (int i = 1; i <= 200; i++) {
            // Un numero es par si al dividirlo entre 2 el residuo es 0
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }

        System.out.println();

        // NOTA: otra forma mas corta seria:
        // for (int i = 2; i <= 200; i += 2) { System.out.print(i + " "); }
    }
}