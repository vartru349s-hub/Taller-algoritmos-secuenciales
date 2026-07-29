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
// EJERCICIO 10 - Determinar si un ano es bisiesto
// Regla: es bisiesto si es divisible por 4,
//        pero NO por 100, salvo que tambien sea divisible por 400.
// ============================================================

import java.util.Scanner;

public class proyec10 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int anio;

        // ---------- ENTRADA ----------
        System.out.print("Digite un ano: ");
        anio = leer.nextInt();

        // ---------- PROCESO Y SALIDA ----------
        // El operador % (modulo) devuelve el residuo de una division.
        // Si el residuo es 0 significa que es divisible exactamente.
        if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
            System.out.println("El ano " + anio + " ES BISIESTO");
        } else {
            System.out.println("El ano " + anio + " NO es bisiesto");
        }

        leer.close();
    }
}
