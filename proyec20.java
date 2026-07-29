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
// EJERCICIO 20 - Buscar un numero en un arreglo de 25 posiciones
// Mostrar si existe y en que posicion
// ============================================================

import java.util.Scanner;

public class proyec20 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int[] numeros = new int[25];

        // ---------- LLENAR ----------
        System.out.println("Digite los 25 numeros del arreglo:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            numeros[i] = leer.nextInt();
        }

        // ---------- DATO A BUSCAR ----------
        System.out.print("\nDigite el numero que desea buscar: ");
        int buscado = leer.nextInt();

        // ---------- PROCESO ----------
        boolean existe = false; // "bandera": empieza en falso
        int veces = 0;

        System.out.println("\n----- RESULTADO DE LA BUSQUEDA -----");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscado) {
                existe = true;
                veces++;
                // Mostramos la posicion real del arreglo y la posicion "humana"
                System.out.println("Encontrado en la posicion " + i
                        + " (casilla numero " + (i + 1) + ")");
            }
        }

        // ---------- SALIDA ----------
        if (existe) {
            System.out.println("El numero " + buscado + " SI existe. Veces encontrado: " + veces);
        } else {
            System.out.println("El numero " + buscado + " NO existe en el arreglo.");
        }

        leer.close();
    }
}