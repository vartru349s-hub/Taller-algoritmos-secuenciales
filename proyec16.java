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
// EJERCICIO 16 - Guardar 10 numeros en un arreglo y mostrarlos
// PARTE IV: Arreglos (vectores)
// ============================================================

import java.util.Scanner;

public class proyec16 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        // Un arreglo es una "caja" con varias casillas.
        // Aqui creamos uno de 10 casillas para numeros enteros.
        // OJO: las posiciones van de 0 a 9 (no de 1 a 10)
        int[] numeros = new int[10];

        // ---------- LLENAR EL ARREGLO ----------
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite el numero " + (i + 1) + ": ");
            numeros[i] = leer.nextInt(); // guardamos en la casilla i
        }

        // ---------- MOSTRAR EL ARREGLO ----------
        System.out.println("\n----- NUMEROS ALMACENADOS -----");
        for (int i = 0; i < numeros.length; i++) { // length = tamano del arreglo
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }

        leer.close();
    }
} 

