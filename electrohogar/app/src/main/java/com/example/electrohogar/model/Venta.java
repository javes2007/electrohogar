package com.example.electrohogar.model;

public class Venta {

    private final int factura;
    private final String fecha;
    private final String codigoProducto;
    private final String nombreProducto;
    private final String clienteNombre;
    private final String clienteDocumento;
    private final int cantidad;
    private final double precioUnitario;
    private final double subtotal;
    private final int porcentajeDescuento;
    private final double descuento;
    private final int porcentajeIva;
    private final double iva;
    private final double total;

    public Venta(int factura, String fecha, String codigoProducto, String nombreProducto,
                 String clienteNombre, String clienteDocumento, int cantidad, double precioUnitario,
                 double subtotal, int porcentajeDescuento, double descuento,
                 int porcentajeIva, double iva, double total) {
        this.factura = factura;
        this.fecha = fecha;
        this.codigoProducto = codigoProducto;
        this.nombreProducto = nombreProducto;
        this.clienteNombre = clienteNombre;
        this.clienteDocumento = clienteDocumento;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
        this.porcentajeDescuento = porcentajeDescuento;
        this.descuento = descuento;
        this.porcentajeIva = porcentajeIva;
        this.iva = iva;
        this.total = total;
    }

    public int getFactura() { return factura; }
    public String getFecha() { return fecha; }
    public String getCodigoProducto() { return codigoProducto; }
    public String getNombreProducto() { return nombreProducto; }
    public String getClienteNombre() { return clienteNombre; }
    public String getClienteDocumento() { return clienteDocumento; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }
    public double getSubtotal() { return subtotal; }
    public int getPorcentajeDescuento() { return porcentajeDescuento; }
    public double getDescuento() { return descuento; }
    public int getPorcentajeIva() { return porcentajeIva; }
    public double getIva() { return iva; }
    public double getTotal() { return total; }
}
