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
// EJERCICIO 2 - Calculo del IVA del 19%
// ============================================================

import java.util.Scanner;

public class Proyec02 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        // Variables
        double valorProducto, valorIva, valorTotal;

        // Constante: el IVA es 19% = 0.19
        final double IVA = 0.19;

        // ---------- ENTRADA ----------
        System.out.print("Digite el valor del producto (sin IVA): ");
        valorProducto = leer.nextDouble();

        // ---------- PROCESO ----------
        valorIva = valorProducto * IVA;      // cuanto vale el impuesto
        valorTotal = valorProducto + valorIva; // valor final a pagar

        // ---------- SALIDA ----------
        System.out.println("\n----- FACTURA -----");
        System.out.println("Valor antes del IVA: $" + valorProducto);
        System.out.println("Valor del IVA (19%): $" + valorIva);
        System.out.println("Valor total a pagar: $" + valorTotal);

        leer.close();
    }
}
