package com.example.electrohogar.data;

import android.content.Context;
import android.database.Cursor;

public class UsuarioRepositorio {

    private final BaseDatos base;

    public UsuarioRepositorio(Context contexto) {
        base = BaseDatos.obtener(contexto);
    }

    public String obtenerRol(String usuario, String contrasena) {
        Cursor cursor = base.getReadableDatabase().rawQuery(
                "SELECT rol FROM " + BaseDatos.T_USUARIOS + " WHERE usuario = ? AND contrasena = ?",
                new String[]{usuario, contrasena});
        String rol = null;
        if (cursor.moveToFirst()) {
            rol = cursor.getString(0);
        }
        cursor.close();
        return rol;
    }
}
