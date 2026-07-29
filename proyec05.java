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
// EJERCICIO 5 - Conversion de temperaturas
// Celsius  ->  Fahrenheit  y  Kelvin
// ============================================================

import java.util.Scanner;

public class proyec05 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        double celsius, fahrenheit, kelvin;

        // ---------- ENTRADA ----------
        System.out.print("Digite la temperatura en grados Celsius: ");
        celsius = leer.nextDouble();

        // ---------- PROCESO ----------
        fahrenheit = (celsius * 9.0 / 5.0) + 32; // formula a Fahrenheit
        kelvin = celsius + 273.15;               // formula a Kelvin

        // ---------- SALIDA ----------
        System.out.println("\n----- CONVERSIONES -----");
        System.out.println(celsius + " C  =  " + fahrenheit + " F");
        System.out.println(celsius + " C  =  " + kelvin + " K");

        leer.close();
    }
}
