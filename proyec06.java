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
// EJERCICIO 6 - Numero positivo, negativo o cero
// PARTE II: Condicionales
// ============================================================

import java.util.Scanner;

public class proyec06 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        double numero;

        // ---------- ENTRADA ----------
        System.out.print("Digite un numero: ");
        numero = leer.nextDouble();

        // ---------- PROCESO Y SALIDA ----------
        // if / else if / else: solo se ejecuta el caso que sea verdadero
        if (numero > 0) {
            System.out.println("El numero " + numero + " es POSITIVO");
        } else if (numero < 0) {
            System.out.println("El numero " + numero + " es NEGATIVO");
        } else {
            System.out.println("El numero es CERO");
        }

        leer.close();
    }
}
