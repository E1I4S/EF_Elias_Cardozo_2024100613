/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto2_springboot_integrador;

/**
 *
 * @author laboratorioasu
 */
public class Producto {
    private Long id;
    private String nombre;
    private double precio;
    public Producto(){}
    public Producto (Long id, String nombre, double precio){
        this.id = id; this.nombre = nombre; this.precio = precio;
    }

    
}
