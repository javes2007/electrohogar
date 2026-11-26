package com.example.electrohogar.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;

import com.example.electrohogar.model.Producto;

import java.util.ArrayList;

public class ProductoRepositorio {

    private static final String COLUMNAS = "codigo, nombre, descripcion, categoria, marca, precio, cantidad";

    private final BaseDatos base;

    public ProductoRepositorio(Context contexto) {
        base = BaseDatos.obtener(contexto);
    }

    public boolean insertar(Producto producto) {
        long id = base.getWritableDatabase().insert(BaseDatos.T_PRODUCTOS, null, aValores(producto));
        return id != -1;
    }

    public Producto buscarPorCodigo(String codigo) {
        Cursor cursor = base.getReadableDatabase().rawQuery(
                "SELECT " + COLUMNAS + " FROM " + BaseDatos.T_PRODUCTOS + " WHERE codigo = ?",
                new String[]{codigo});
        Producto producto = null;
        if (cursor.moveToFirst()) {
            producto = desdeCursor(cursor);
        }
        cursor.close();
        return producto;
    }

    public boolean actualizar(Producto producto) {
        int filas = base.getWritableDatabase().update(BaseDatos.T_PRODUCTOS, aValores(producto),
                "codigo = ?", new String[]{producto.getCodigo()});
        return filas > 0;
    }

    public boolean eliminar(String codigo) {
        int filas = base.getWritableDatabase().delete(BaseDatos.T_PRODUCTOS,
                "codigo = ?", new String[]{codigo});
        return filas > 0;
    }

    public ArrayList<Producto> listar() {
        ArrayList<Producto> productos = new ArrayList<>();
        Cursor cursor = base.getReadableDatabase().rawQuery(
                "SELECT " + COLUMNAS + " FROM " + BaseDatos.T_PRODUCTOS + " ORDER BY nombre", null);
        while (cursor.moveToNext()) {
            productos.add(desdeCursor(cursor));
        }
        cursor.close();
        return productos;
    }

    private ContentValues aValores(Producto producto) {
        ContentValues valores = new ContentValues();
        valores.put("codigo", producto.getCodigo());
        valores.put("nombre", producto.getNombre());
        valores.put("descripcion", producto.getDescripcion());
        valores.put("categoria", producto.getCategoria());
        valores.put("marca", producto.getMarca());
        valores.put("precio", producto.getPrecio());
        valores.put("cantidad", producto.getCantidad());
        return valores;
    }

    private Producto desdeCursor(Cursor cursor) {
        return new Producto(cursor.getString(0), cursor.getString(1), cursor.getString(2),
                cursor.getString(3), cursor.getString(4), cursor.getDouble(5), cursor.getInt(6));
    }
}
