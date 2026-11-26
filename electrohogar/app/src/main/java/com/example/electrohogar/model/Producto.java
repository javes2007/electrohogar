package com.example.electrohogar.model;

public class Producto {

    private final String codigo;
    private final String nombre;
    private final String descripcion;
    private final String categoria;
    private final String marca;
    private final double precio;
    private final int cantidad;

    public Producto(String codigo, String nombre, String descripcion, String categoria, String marca,
                    double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.marca = marca;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getMarca() {
        return marca;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }
}
