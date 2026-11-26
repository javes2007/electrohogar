package com.example.electrohogar.ui;

import android.os.Bundle;
import android.widget.ListView;

import com.example.electrohogar.R;
import com.example.electrohogar.data.VentaRepositorio;

public class PantallaHistorial extends PantallaBase {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla_historial);

        ListView lista = findViewById(R.id.lista);
        lista.setEmptyView(findViewById(R.id.tvVacio));
        lista.setAdapter(new VentaAdapter(this, new VentaRepositorio(this).listar()));
        configurarCerrarSesion();
    }
}
