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
// EJERCICIO 13 - Suma de los primeros 100 numeros naturales
// ============================================================

public class proyec13 {

    public static void main(String[] args) {

        // El acumulador SIEMPRE debe empezar en 0
        int suma = 0;

        for (int i = 1; i <= 100; i++) {
            suma = suma + i; // se le agrega el valor de i a lo que ya habia
        }

        System.out.println("La suma de los primeros 100 numeros naturales es: " + suma);
    }
}