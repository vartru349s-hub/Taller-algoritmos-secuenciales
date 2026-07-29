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
// EJERCICIO 11 - Mostrar los numeros del 1 al 100
// PARTE III: Ciclos
// ============================================================

public class proyec11{

    public static void main(String[] args) {

        System.out.println("----- NUMEROS DEL 1 AL 100 -----");

        // Ciclo for:
        //   int i = 1   -> arranca en 1
        //   i <= 100    -> se repite mientras i sea menor o igual a 100
        //   i++         -> suma 1 a i en cada vuelta
        for (int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
        }

        System.out.println(); // salto de linea al final
    }
}