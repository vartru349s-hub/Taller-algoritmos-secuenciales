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
// EJERCICIO 7 - Clasificacion por edad
// Nino, Adolescente, Adulto, Adulto mayor
// ============================================================

import java.util.Scanner;

public class proyec07 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int edad; // int porque la edad es un numero entero

        // ---------- ENTRADA ----------
        System.out.print("Digite la edad de la persona: ");
        edad = leer.nextInt();

        // ---------- PROCESO Y SALIDA ----------
        if (edad < 0) {
            System.out.println("Error: la edad no puede ser negativa.");
        } else if (edad <= 11) {
            System.out.println("Clasificacion: NINO");
        } else if (edad <= 17) {
            System.out.println("Clasificacion: ADOLESCENTE");
        } else if (edad <= 59) {
            System.out.println("Clasificacion: ADULTO");
        } else {
            System.out.println("Clasificacion: ADULTO MAYOR");
        }

        leer.close();
    }
}
