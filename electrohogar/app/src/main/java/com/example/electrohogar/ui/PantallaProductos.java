package com.example.electrohogar.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import com.example.electrohogar.R;
import com.example.electrohogar.data.ProductoRepositorio;
import com.example.electrohogar.model.Categoria;
import com.example.electrohogar.model.Marcas;
import com.example.electrohogar.model.Producto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public class PantallaProductos extends PantallaBase {

    private EditText etCodigo;
    private EditText etNombre;
    private EditText etDescripcion;
    private EditText etPrecio;
    private EditText etCantidad;
    private Spinner spCategoria;
    private Spinner spMarca;
    private ArrayAdapter<String> adaptadorCategorias;
    private ArrayAdapter<String> adaptadorMarcas;
    private ProductoRepositorio productos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla_productos);

        productos = new ProductoRepositorio(this);
        etCodigo = findViewById(R.id.etCodigo);
        etNombre = findViewById(R.id.etNombre);
        etDescripcion = findViewById(R.id.etDescripcion);
        etPrecio = findViewById(R.id.etPrecio);
        etCantidad = findViewById(R.id.etCantidad);
        spCategoria = findViewById(R.id.spCategoria);
        spMarca = findViewById(R.id.spMarca);

        adaptadorCategorias = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,
                new ArrayList<>(Arrays.asList(Categoria.nombres())));
        adaptadorCategorias.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategoria.setAdapter(adaptadorCategorias);

        adaptadorMarcas = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,
                new ArrayList<>(Arrays.asList(Marcas.LISTA)));
        adaptadorMarcas.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spMarca.setAdapter(adaptadorMarcas);

        findViewById(R.id.btnGuardar).setOnClickListener(v -> guardar());
        findViewById(R.id.btnBuscar).setOnClickListener(v -> buscar());
        findViewById(R.id.btnModificar).setOnClickListener(v -> modificar());
        findViewById(R.id.btnEliminar).setOnClickListener(v -> eliminar());
        configurarCerrarSesion();
    }

    private Producto leerFormulario() {
        String codigo = etCodigo.getText().toString().trim();
        String nombre = etNombre.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();
        String precioTexto = etPrecio.getText().toString().trim();
        String cantidadTexto = etCantidad.getText().toString().trim();
        String categoria = (String) spCategoria.getSelectedItem();
        String marca = (String) spMarca.getSelectedItem();

        if (codigo.isEmpty() || nombre.isEmpty() || descripcion.isEmpty()
                || precioTexto.isEmpty() || cantidadTexto.isEmpty()) {
            mensaje(R.string.msg_campos_vacios);
            return null;
        }

        double precio;
        int cantidad;
        try {
            precio = Double.parseDouble(precioTexto);
            cantidad = Integer.parseInt(cantidadTexto);
        } catch (NumberFormatException e) {
            mensaje(R.string.msg_valores_invalidos);
            return null;
        }

        if (precio <= 0) {
            mensaje(R.string.msg_precio_invalido);
            return null;
        }
        if (cantidad < 0) {
            mensaje(R.string.msg_cantidad_invalida);
            return null;
        }
        return new Producto(codigo, nombre, descripcion, categoria, marca, precio, cantidad);
    }

    private String leerCodigo() {
        String codigo = etCodigo.getText().toString().trim();
        if (codigo.isEmpty()) {
            mensaje(R.string.msg_codigo_vacio);
        }
        return codigo;
    }

    private void limpiar() {
        etCodigo.setText("");
        etNombre.setText("");
        etDescripcion.setText("");
        etPrecio.setText("");
        etCantidad.setText("");
        spCategoria.setSelection(0);
        spMarca.setSelection(0);
    }

    private void guardar() {
        Producto producto = leerFormulario();
        if (producto == null) {
            return;
        }
        if (productos.insertar(producto)) {
            mensaje(R.string.msg_producto_guardado);
            limpiar();
        } else {
            mensaje(R.string.msg_codigo_duplicado);
        }
    }

    private void buscar() {
        String codigo = leerCodigo();
        if (codigo.isEmpty()) {
            return;
        }
        Producto producto = productos.buscarPorCodigo(codigo);
        if (producto == null) {
            mensaje(R.string.msg_producto_no_existe);
            return;
        }
        etNombre.setText(producto.getNombre());
        etDescripcion.setText(producto.getDescripcion());
        etPrecio.setText(BigDecimal.valueOf(producto.getPrecio()).stripTrailingZeros().toPlainString());
        etCantidad.setText(String.valueOf(producto.getCantidad()));
        spCategoria.setSelection(adaptadorCategorias.getPosition(producto.getCategoria()));

        int posicionMarca = adaptadorMarcas.getPosition(producto.getMarca());
        if (posicionMarca < 0) {
            adaptadorMarcas.add(producto.getMarca());
            posicionMarca = adaptadorMarcas.getPosition(producto.getMarca());
        }
        spMarca.setSelection(posicionMarca);
    }

    private void modificar() {
        Producto producto = leerFormulario();
        if (producto == null) {
            return;
        }
        if (productos.actualizar(producto)) {
            mensaje(R.string.msg_producto_modificado);
        } else {
            mensaje(R.string.msg_producto_no_existe);
        }
    }

    private void eliminar() {
        String codigo = leerCodigo();
        if (codigo.isEmpty()) {
            return;
        }
        if (productos.eliminar(codigo)) {
            mensaje(R.string.msg_producto_eliminado);
            limpiar();
        } else {
            mensaje(R.string.msg_producto_no_existe);
        }
    }
}
