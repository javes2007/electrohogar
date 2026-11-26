package com.example.electrohogar.ui;

import android.os.Bundle;
import android.widget.ListView;

import com.example.electrohogar.R;
import com.example.electrohogar.data.ProductoRepositorio;

public class PantallaInventario extends PantallaBase {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla_inventario);

        ListView lista = findViewById(R.id.lista);
        lista.setEmptyView(findViewById(R.id.tvVacio));
        lista.setAdapter(new ProductoAdapter(this, new ProductoRepositorio(this).listar()));
        configurarCerrarSesion();
    }
}
