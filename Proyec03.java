/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyec01;

/**
 *
 * @author SERGIO DAVID VARGAS
 */// ============================================================
// EJERCICIO 3 - Nota definitiva ponderada
// Parcial 1 = 30%, Parcial 2 = 30%, Proyecto final = 40%
// ============================================================

import java.util.Scanner;

public class Proyec03 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        double parcial1, parcial2, proyecto, definitiva;

        // ---------- ENTRADA ----------
        System.out.print("Digite la nota del Parcial 1 (30%): ");
        parcial1 = leer.nextDouble();

        System.out.print("Digite la nota del Parcial 2 (30%): ");
        parcial2 = leer.nextDouble();

        System.out.print("Digite la nota del Proyecto Final (40%): ");
        proyecto = leer.nextDouble();

        // ---------- PROCESO ----------
        // Cada nota se multiplica por su porcentaje y luego se suman
        definitiva = (parcial1 * 0.30) + (parcial2 * 0.30) + (proyecto * 0.40);

        // ---------- SALIDA ----------
        System.out.println("\n----- RESULTADO -----");
        System.out.println("La nota definitiva es: " + definitiva);

        leer.close();
    }
}