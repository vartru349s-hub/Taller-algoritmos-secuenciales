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
// EJERCICIO 4 - Liquidacion de salario
// Descuentos: salud 4% y pension 4%
// ============================================================

import java.util.Scanner;

public class Proyec04 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        double horas, valorHora, salarioBruto, salud, pension, salarioNeto;

        // ---------- ENTRADA ----------
        System.out.print("Digite las horas trabajadas: ");
        horas = leer.nextDouble();

        System.out.print("Digite el valor por hora: ");
        valorHora = leer.nextDouble();

        // ---------- PROCESO ----------
        salarioBruto = horas * valorHora;   // lo que gana antes de descuentos
        salud = salarioBruto * 0.04;        // 4% de salud
        pension = salarioBruto * 0.04;      // 4% de pension
        salarioNeto = salarioBruto - salud - pension; // lo que recibe realmente

        // ---------- SALIDA ----------
        System.out.println("\n----- DESPRENDIBLE DE PAGO -----");
        System.out.println("Salario bruto:      $" + salarioBruto);
        System.out.println("Descuento salud:    $" + salud);
        System.out.println("Descuento pension:  $" + pension);
        System.out.println("Salario neto:       $" + salarioNeto);

        leer.close();
    }
}
