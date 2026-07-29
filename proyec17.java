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
// EJERCICIO 17 - Arreglo de 15 numeros: mayor y menor
// ============================================================

import java.util.Scanner;

public class proyec17 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int[] numeros = new int[15];

        // ---------- LLENAR ----------
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite el numero " + (i + 1) + ": ");
            numeros[i] = leer.nextInt();
        }

        // ---------- PROCESO ----------
        // Suponemos que el primero es el mayor y tambien el menor,
        // luego comparamos con los demas para corregir.
        int mayor = numeros[0];
        int menor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        // ---------- SALIDA ----------
        System.out.println("\n----- RESULTADOS -----");
        System.out.println("Numero mayor: " + mayor);
        System.out.println("Numero menor: " + menor);

        leer.close();
    }
}