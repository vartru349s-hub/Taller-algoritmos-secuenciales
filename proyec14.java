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
// EJERCICIO 14 - Leer 10 numeros, calcular suma y promedio
// ============================================================

import java.util.Scanner;

public class proyec14 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        double numero;
        double suma = 0;    // acumulador en 0
        double promedio;

        // Se repite 10 veces: una por cada numero
        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite el numero " + i + ": ");
            numero = leer.nextDouble();
            suma = suma + numero; // acumulamos
        }

        promedio = suma / 10; // el promedio es la suma dividida en la cantidad

        System.out.println("\n----- RESULTADOS -----");
        System.out.println("Suma:     " + suma);
        System.out.println("Promedio: " + promedio);

        leer.close();
    }
}