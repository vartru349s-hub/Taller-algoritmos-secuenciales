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
// EJERCICIO 8 - Descuento del 10% si la compra supera $200.000
// ============================================================

import java.util.Scanner;

public class proyec08 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        double compra, descuento, total;

        // ---------- ENTRADA ----------
        System.out.print("Digite el valor total de la compra: ");
        compra = leer.nextDouble();

        // ---------- PROCESO ----------
        if (compra > 200000) {
            descuento = compra * 0.10; // 10% de descuento
        } else {
            descuento = 0;             // no hay descuento
        }

        total = compra - descuento;

        // ---------- SALIDA ----------
        System.out.println("\n----- RESUMEN DE COMPRA -----");
        System.out.println("Valor de la compra: $" + compra);
        System.out.println("Descuento aplicado: $" + descuento);
        System.out.println("Valor a pagar:      $" + total);

        leer.close();
    }
}
