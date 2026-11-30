/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.proyecto1_poo_avanzado;

/**
 *
 * @author laboratorioasu
 */
public class Main {
    
    public static void main(String[] args) {
          Pagable emp = new EmpleadoAsalariado("Derlis Caballero", 4500000.0);
     System.out.println("Sueldo liquidado: Gs. " + emp.calcularSueldo());
    }
    
}
    
