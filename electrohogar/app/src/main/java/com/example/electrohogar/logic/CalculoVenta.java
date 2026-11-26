package com.example.electrohogar.logic;

import com.example.electrohogar.model.Categoria;

public class CalculoVenta {

    public static final int IVA_PORCENTAJE = 19;

    private final int porcentaje;
    private final double subtotal;
    private final double descuento;
    private final double base;
    private final double iva;
    private final double total;

    public CalculoVenta(double precio, int cantidad, Categoria categoria) {
        this.porcentaje = categoria.getDescuento();
        this.subtotal = precio * cantidad;
        this.descuento = subtotal * porcentaje / 100.0;
        // El IVA se calcula sobre el valor ya descontado.
        this.base = subtotal - descuento;
        this.iva = base * IVA_PORCENTAJE / 100.0;
        this.total = base + iva;
    }

    public int getPorcentaje() { return porcentaje; }
    public double getSubtotal() { return subtotal; }
    public double getDescuento() { return descuento; }
    public double getBase() { return base; }
    public double getIva() { return iva; }
    public double getTotal() { return total; }
}
