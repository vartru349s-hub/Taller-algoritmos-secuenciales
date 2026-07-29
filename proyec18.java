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
// EJERCICIO 18 - Arreglo de 20 numeros:
// promedio, cantidad de pares y cantidad de impares
// ============================================================

import java.util.Scanner;

public class proyec18 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int[] numeros = new int[20];
        double suma = 0;
        int pares = 0;
        int impares = 0;

        // ---------- LLENAR ----------
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite el numero " + (i + 1) + ": ");
            numeros[i] = leer.nextInt();
        }

        // ---------- PROCESO ----------
        for (int i = 0; i < numeros.length; i++) {
            suma = suma + numeros[i]; // acumulamos para el promedio

            if (numeros[i] % 2 == 0) {
                pares++;   // residuo 0 -> par
            } else {
                impares++; // residuo distinto de 0 -> impar
            }
        }

        // ---------- SALIDA ----------
        System.out.println("\n----- RESULTADOS -----");
        System.out.println("Promedio: " + (suma / numeros.length));
        System.out.println("Cantidad de pares:   " + pares);
        System.out.println("Cantidad de impares: " + impares);

        leer.close();
    }
}