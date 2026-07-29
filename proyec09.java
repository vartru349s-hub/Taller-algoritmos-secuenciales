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
// EJERCICIO 9 - Mayor, menor o iguales
// ============================================================

import java.util.Scanner;

public class proyec09 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        double num1, num2;

        // ---------- ENTRADA ----------
        System.out.print("Digite el primer numero: ");
        num1 = leer.nextDouble();

        System.out.print("Digite el segundo numero: ");
        num2 = leer.nextDouble();

        // ---------- PROCESO Y SALIDA ----------
        if (num1 == num2) {
            System.out.println("Los dos numeros son IGUALES");
        } else if (num1 > num2) {
            System.out.println("Mayor: " + num1);
            System.out.println("Menor: " + num2);
        } else {
            System.out.println("Mayor: " + num2);
            System.out.println("Menor: " + num1);
        }

        leer.close();
    }
}