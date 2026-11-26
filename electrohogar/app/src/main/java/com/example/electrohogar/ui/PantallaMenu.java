package com.example.electrohogar.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.example.electrohogar.R;
import com.example.electrohogar.data.BaseDatos;

public class PantallaMenu extends PantallaBase {

    public static final String EXTRA_ROL = "rol";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla_menu);

        boolean esAdmin = BaseDatos.ROL_ADMIN.equals(getIntent().getStringExtra(EXTRA_ROL));

        TextView tvSesion = findViewById(R.id.tvSesion);
        tvSesion.setText(getString(R.string.menu_sesion,
                getString(esAdmin ? R.string.rol_administrador : R.string.rol_vendedor)));

        View btnProductos = findViewById(R.id.btnProductos);
        View btnInventario = findViewById(R.id.btnInventario);
        View btnVenta = findViewById(R.id.btnVenta);
        View btnHistorial = findViewById(R.id.btnHistorial);

        btnProductos.setVisibility(esAdmin ? View.VISIBLE : View.GONE);
        btnHistorial.setVisibility(esAdmin ? View.VISIBLE : View.GONE);
        btnVenta.setVisibility(esAdmin ? View.GONE : View.VISIBLE);
        btnInventario.setVisibility(View.VISIBLE);

        btnProductos.setOnClickListener(v -> abrir(PantallaProductos.class));
        btnInventario.setOnClickListener(v -> abrir(PantallaInventario.class));
        btnVenta.setOnClickListener(v -> abrir(PantallaVenta.class));
        btnHistorial.setOnClickListener(v -> abrir(PantallaHistorial.class));
        configurarCerrarSesion();
    }

    private void abrir(Class<?> destino) {
        startActivity(new Intent(this, destino));
    }
}
