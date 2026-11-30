/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1_poo_avanzado;

/**
 *
 * @author laboratorioasu
 */
public abstract class Empleado implements Pagable{
    protected String nombre;
    public Empleado(String nombre) {this.nombre = nombre; }
    public String getNombre() {return nombre;}
}
