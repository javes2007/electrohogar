package com.example.electrohogar.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import com.example.electrohogar.R;
import com.example.electrohogar.data.UsuarioRepositorio;

public class PantallaLogin extends PantallaBase {

    private EditText etUsuario;
    private EditText etContrasena;
    private UsuarioRepositorio usuarios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla_login);

        usuarios = new UsuarioRepositorio(this);
        etUsuario = findViewById(R.id.etUsuario);
        etContrasena = findViewById(R.id.etContrasena);

        findViewById(R.id.btnIngresar).setOnClickListener(v -> ingresar());
    }

    private void ingresar() {
        String usuario = etUsuario.getText().toString().trim();
        String contrasena = etContrasena.getText().toString();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            mensaje(R.string.msg_campos_vacios);
            return;
        }

        String rol = usuarios.obtenerRol(usuario, contrasena);
        if (rol == null) {
            mensaje(R.string.msg_credenciales);
            return;
        }

        etUsuario.setText("");
        etContrasena.setText("");

        Intent intent = new Intent(this, PantallaMenu.class);
        intent.putExtra(PantallaMenu.EXTRA_ROL, rol);
        startActivity(intent);
    }
}
