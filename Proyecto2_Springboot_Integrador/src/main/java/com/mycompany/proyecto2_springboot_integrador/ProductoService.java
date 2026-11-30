/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto2_springboot_integrador;

/**
 *
 * @author laboratorioasu
 */
@Service
public class ProductoService {
    private List<Producto> lista = new ArrayList<>();
    public List<Producto> obtenerTodos() {return lista;}
    public Producto guardar(Producto p) {lista.add(p); return p;}
   
}
