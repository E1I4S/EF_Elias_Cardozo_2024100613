/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1_poo_avanzado;

/**
 *
 * @author laboratorioasu
 */
public class EmpleadoAsalariado extends Empleado {
    private double salarioMensual;
    public EmpleadoAsalariado (String nombre, double salarioMensual)
    {super (nombre);
    this.salarioMensual = salarioMensual;
    }
    @Override
    public double calcularSueldo(){return salarioMensual;}
}
