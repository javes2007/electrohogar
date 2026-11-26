package com.example.electrohogar.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.electrohogar.R;
import com.example.electrohogar.data.ProductoRepositorio;
import com.example.electrohogar.logic.CalculoVenta;
import com.example.electrohogar.logic.ServicioVenta;
import com.example.electrohogar.model.Categoria;
import com.example.electrohogar.model.Producto;
import com.example.electrohogar.model.Venta;
import com.example.electrohogar.util.Formato;

import java.util.ArrayList;
import java.util.List;

public class PantallaVenta extends PantallaBase {

    private Spinner spProducto;
    private EditText etCliente;
    private EditText etDocumento;
    private EditText etCantidad;
    private TextView tvProducto;
    private TextView tvResultado;
    private ArrayAdapter<String> adaptadorProductos;
    private final List<Producto> listaProductos = new ArrayList<>();
    private ProductoRepositorio productos;
    private ServicioVenta servicio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla_venta);

        productos = new ProductoRepositorio(this);
        servicio = new ServicioVenta(this);
        spProducto = findViewById(R.id.spProducto);
        etCliente = findViewById(R.id.etCliente);
        etDocumento = findViewById(R.id.etDocumento);
        etCantidad = findViewById(R.id.etCantidad);
        tvProducto = findViewById(R.id.tvProducto);
        tvResultado = findViewById(R.id.tvResultado);

        adaptadorProductos = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, new ArrayList<>());
        adaptadorProductos.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spProducto.setAdapter(adaptadorProductos);
        spProducto.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> padre, View vista, int posicion, long id) {
                mostrarDetalle();
            }

            @Override
            public void onNothingSelected(AdapterView<?> padre) {
                tvProducto.setText("");
            }
        });

        findViewById(R.id.btnCalcular).setOnClickListener(v -> calcular());
        findViewById(R.id.btnVender).setOnClickListener(v -> vender());
        configurarCerrarSesion();

        cargarProductos(null);
    }

    private void cargarProductos(String codigoASeleccionar) {
        listaProductos.clear();
        listaProductos.addAll(productos.listar());
        adaptadorProductos.clear();

        int posicion = 0;
        for (int i = 0; i < listaProductos.size(); i++) {
            Producto p = listaProductos.get(i);
            adaptadorProductos.add(p.getCodigo() + " - " + p.getNombre());
            if (p.getCodigo().equals(codigoASeleccionar)) {
                posicion = i;
            }
        }
        if (!listaProductos.isEmpty()) {
            spProducto.setSelection(posicion);
        }
        mostrarDetalle();
    }

    private Producto obtenerProducto() {
        int posicion = spProducto.getSelectedItemPosition();
        if (listaProductos.isEmpty() || posicion < 0 || posicion >= listaProductos.size()) {
            mensaje(R.string.msg_sin_productos);
            return null;
        }
        Producto producto = productos.buscarPorCodigo(listaProductos.get(posicion).getCodigo());
        if (producto == null) {
            mensaje(R.string.msg_producto_no_existe);
        }
        return producto;
    }

    private void mostrarDetalle() {
        int posicion = spProducto.getSelectedItemPosition();
        if (listaProductos.isEmpty() || posicion < 0 || posicion >= listaProductos.size()) {
            tvProducto.setText(R.string.msg_sin_productos);
            return;
        }
        Producto p = productos.buscarPorCodigo(listaProductos.get(posicion).getCodigo());
        if (p == null) {
            tvProducto.setText("");
            return;
        }
        tvProducto.setText(getString(R.string.venta_detalle_producto, p.getNombre(), p.getDescripcion(),
                p.getCategoria(), p.getMarca(), Formato.moneda(p.getPrecio()), p.getCantidad(),
                Categoria.desdeNombre(p.getCategoria()).getDescuento()));
    }

    private Integer leerCantidad() {
        String texto = etCantidad.getText().toString().trim();
        if (texto.isEmpty()) {
            mensaje(R.string.msg_campos_vacios);
            return null;
        }
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            mensaje(R.string.msg_valores_invalidos);
            return null;
        }
    }

    private void calcular() {
        Producto producto = obtenerProducto();
        Integer cantidad = leerCantidad();
        if (producto == null || cantidad == null) {
            return;
        }
        String error = servicio.validar(producto, cantidad);
        if (error != null) {
            mensaje(error);
            return;
        }
        CalculoVenta calculo = servicio.calcular(producto, cantidad);
        tvResultado.setText(getString(R.string.venta_resultado, Formato.moneda(calculo.getSubtotal()),
                calculo.getPorcentaje(), Formato.moneda(calculo.getDescuento()),
                Formato.moneda(calculo.getBase()), CalculoVenta.IVA_PORCENTAJE,
                Formato.moneda(calculo.getIva()), Formato.moneda(calculo.getTotal())));
    }

    private void vender() {
        String cliente = etCliente.getText().toString().trim();
        String documento = etDocumento.getText().toString().trim();
        if (cliente.isEmpty() || documento.isEmpty()) {
            mensaje(R.string.msg_cliente_vacio);
            return;
        }

        Producto producto = obtenerProducto();
        Integer cantidad = leerCantidad();
        if (producto == null || cantidad == null) {
            return;
        }
        String error = servicio.validar(producto, cantidad);
        if (error != null) {
            mensaje(error);
            return;
        }

        Venta venta = servicio.vender(producto, cantidad, cliente, documento);
        tvResultado.setText(getString(R.string.venta_factura, venta.getFactura(),
                venta.getClienteNombre(), venta.getClienteDocumento(),
                Formato.moneda(venta.getSubtotal()), venta.getPorcentajeDescuento(),
                Formato.moneda(venta.getDescuento()), venta.getPorcentajeIva(),
                Formato.moneda(venta.getIva()), Formato.moneda(venta.getTotal())));

        etCliente.setText("");
        etDocumento.setText("");
        etCantidad.setText("");
        cargarProductos(producto.getCodigo());
        mensaje(R.string.msg_venta_registrada);
    }
}
