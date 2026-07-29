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
// EJERCICIO 19 - Notas de 30 estudiantes
// Mayor, menor, promedio, aprobados y reprobados
// (se aprueba con nota mayor o igual a 3.0)
// ============================================================

import java.util.Scanner;

public class proyec19 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        final int TOTAL = 30;          // cantidad de estudiantes
        final double NOTA_MINIMA = 3.0; // nota para aprobar

        double[] notas = new double[TOTAL];
        double suma = 0;
        int aprobados = 0;
        int reprobados = 0;

        // ---------- LLENAR ----------
        for (int i = 0; i < TOTAL; i++) {
            System.out.print("Digite la nota del estudiante " + (i + 1) + ": ");
            notas[i] = leer.nextDouble();
        }

        // ---------- PROCESO ----------
        double mayor = notas[0];
        double menor = notas[0];

        for (int i = 0; i < TOTAL; i++) {
            suma = suma + notas[i];

            if (notas[i] > mayor) {
                mayor = notas[i];
            }
            if (notas[i] < menor) {
                menor = notas[i];
            }
            if (notas[i] >= NOTA_MINIMA) {
                aprobados++;
            } else {
                reprobados++;
            }
        }

        // ---------- SALIDA ----------
        System.out.println("\n----- INFORME DEL GRUPO -----");
        System.out.println("Nota mayor: " + mayor);
        System.out.println("Nota menor: " + menor);
        System.out.println("Promedio del grupo: " + (suma / TOTAL));
        System.out.println("Aprobados:  " + aprobados);
        System.out.println("Reprobados: " + reprobados);

        leer.close();
    }
}