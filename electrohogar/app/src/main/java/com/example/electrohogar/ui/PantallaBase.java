package com.example.electrohogar.ui;

import android.content.Intent;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.electrohogar.R;

public abstract class PantallaBase extends AppCompatActivity {

    protected void configurarCerrarSesion() {
        findViewById(R.id.btnCerrar).setOnClickListener(v -> cerrarSesion());
    }

    protected void cerrarSesion() {
        Intent intent = new Intent(this, PantallaLogin.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    protected void mensaje(int recurso) {
        Toast.makeText(this, recurso, Toast.LENGTH_SHORT).show();
    }

    protected void mensaje(String texto) {
        Toast.makeText(this, texto, Toast.LENGTH_SHORT).show();
    }
}
