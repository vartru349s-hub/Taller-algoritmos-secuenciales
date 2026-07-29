/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyec01;

/**
 *
 * @author SERGIO DAVID VARGAS
 */

import java.util.Scanner; // Libreria que permite leer datos por teclado

public class Proyec01{

    public static void main(String[] args) {

        // Creamos el objeto Scanner para leer lo que el usuario escriba
        Scanner leer = new Scanner(System.in);

        // Declaramos las variables (double porque pueden tener decimales)
        double base, altura, area, perimetro;

        // ---------- ENTRADA DE DATOS ----------
        System.out.print("Digite la base del rectangulo: ");
        base = leer.nextDouble(); // guardamos el numero digitado en 'base'

        System.out.print("Digite la altura del rectangulo: ");
        altura = leer.nextDouble();

        // ---------- PROCESO (las formulas) ----------
        area = base * altura;              // Area = base por altura
        perimetro = 2 * (base + altura);   // Perimetro = 2 por (base + altura)

        // ---------- SALIDA DE DATOS ----------
        System.out.println("\n----- RESULTADOS -----");
        System.out.println("Area del rectangulo: " + area);
        System.out.println("Perimetro del rectangulo: " + perimetro);

        leer.close(); // Cerramos el Scanner (buena practica)
    }
}
