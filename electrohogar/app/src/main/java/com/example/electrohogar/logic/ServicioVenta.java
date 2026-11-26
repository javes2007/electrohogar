package com.example.electrohogar.logic;

import android.content.Context;

import com.example.electrohogar.R;
import com.example.electrohogar.data.VentaRepositorio;
import com.example.electrohogar.model.Categoria;
import com.example.electrohogar.model.Producto;
import com.example.electrohogar.model.Venta;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ServicioVenta {

    private final Context contexto;
    private final VentaRepositorio ventas;

    public ServicioVenta(Context contexto) {
        this.contexto = contexto;
        this.ventas = new VentaRepositorio(contexto);
    }

    public String validar(Producto producto, int cantidad) {
        if (producto.getCantidad() == 0) {
            return contexto.getString(R.string.msg_sin_unidades);
        }
        if (cantidad <= 0) {
            return contexto.getString(R.string.msg_cantidad_cero);
        }
        if (cantidad > producto.getCantidad()) {
            return contexto.getString(R.string.msg_stock_insuficiente, producto.getCantidad());
        }
        return null;
    }

    public CalculoVenta calcular(Producto producto, int cantidad) {
        return new CalculoVenta(producto.getPrecio(), cantidad, Categoria.desdeNombre(producto.getCategoria()));
    }

    public Venta vender(Producto producto, int cantidad, String clienteNombre, String clienteDocumento) {
        CalculoVenta calculo = calcular(producto, cantidad);
        String fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());

        Venta venta = new Venta(ventas.siguienteFactura(), fecha, producto.getCodigo(), producto.getNombre(),
                clienteNombre, clienteDocumento, cantidad, producto.getPrecio(),
                calculo.getSubtotal(), calculo.getPorcentaje(), calculo.getDescuento(),
                CalculoVenta.IVA_PORCENTAJE, calculo.getIva(), calculo.getTotal());

        ventas.registrarVenta(venta, producto.getCantidad() - cantidad);
        return venta;
    }
}
