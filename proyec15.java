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
// EJERCICIO 15 - Leer numeros hasta que el usuario digite 0
// Mostrar: cantidad, suma y promedio
// ============================================================

import java.util.Scanner;

public class proyec15 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        double numero;
        double suma = 0;
        int cantidad = 0; // contador de cuantos numeros se digitaron

        System.out.println("Digite numeros. Para terminar digite 0.\n");

        // Primera lectura antes de entrar al ciclo
        System.out.print("Digite un numero: ");
        numero = leer.nextDouble();

        // El ciclo while se repite MIENTRAS el numero sea distinto de 0
        while (numero != 0) {
            suma = suma + numero; // acumula
            cantidad++;           // cuenta (cantidad = cantidad + 1)

            System.out.print("Digite un numero: ");
            numero = leer.nextDouble();
        }

        System.out.println("\n----- RESULTADOS -----");
        System.out.println("Cantidad de numeros: " + cantidad);
        System.out.println("Suma: " + suma);

        // Validacion: no se puede dividir entre 0
        if (cantidad > 0) {
            System.out.println("Promedio: " + (suma / cantidad));
        } else {
            System.out.println("Promedio: no se puede calcular (no digito numeros)");
        }

        leer.close();
    }
}
