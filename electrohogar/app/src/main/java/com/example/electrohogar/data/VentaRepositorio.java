package com.example.electrohogar.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.electrohogar.model.Venta;

import java.util.ArrayList;

public class VentaRepositorio {

    private final BaseDatos base;

    public VentaRepositorio(Context contexto) {
        base = BaseDatos.obtener(contexto);
    }

    public int siguienteFactura() {
        Cursor cursor = base.getReadableDatabase().rawQuery(
                "SELECT COALESCE(MAX(factura), 0) + 1 FROM " + BaseDatos.T_VENTAS, null);
        cursor.moveToFirst();
        int factura = cursor.getInt(0);
        cursor.close();
        return factura;
    }

    public void registrarVenta(Venta venta, int nuevoStock) {
        SQLiteDatabase db = base.getWritableDatabase();
        db.beginTransaction();
        try {
            db.insert(BaseDatos.T_VENTAS, null, aValores(venta));

            ContentValues stock = new ContentValues();
            stock.put("cantidad", nuevoStock);
            db.update(BaseDatos.T_PRODUCTOS, stock, "codigo = ?", new String[]{venta.getCodigoProducto()});

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    public ArrayList<Venta> listar() {
        ArrayList<Venta> ventas = new ArrayList<>();
        Cursor cursor = base.getReadableDatabase().rawQuery(
                "SELECT factura, fecha, codigo_producto, nombre_producto, cliente_nombre, cliente_documento, "
                        + "cantidad, precio_unitario, subtotal, porcentaje_descuento, descuento, "
                        + "porcentaje_iva, iva, total FROM " + BaseDatos.T_VENTAS + " ORDER BY id DESC", null);
        while (cursor.moveToNext()) {
            ventas.add(new Venta(cursor.getInt(0), cursor.getString(1), cursor.getString(2),
                    cursor.getString(3), cursor.getString(4), cursor.getString(5),
                    cursor.getInt(6), cursor.getDouble(7), cursor.getDouble(8),
                    cursor.getInt(9), cursor.getDouble(10), cursor.getInt(11),
                    cursor.getDouble(12), cursor.getDouble(13)));
        }
        cursor.close();
        return ventas;
    }

    private ContentValues aValores(Venta venta) {
        ContentValues valores = new ContentValues();
        valores.put("factura", venta.getFactura());
        valores.put("fecha", venta.getFecha());
        valores.put("codigo_producto", venta.getCodigoProducto());
        valores.put("nombre_producto", venta.getNombreProducto());
        valores.put("cliente_nombre", venta.getClienteNombre());
        valores.put("cliente_documento", venta.getClienteDocumento());
        valores.put("cantidad", venta.getCantidad());
        valores.put("precio_unitario", venta.getPrecioUnitario());
        valores.put("subtotal", venta.getSubtotal());
        valores.put("porcentaje_descuento", venta.getPorcentajeDescuento());
        valores.put("descuento", venta.getDescuento());
        valores.put("porcentaje_iva", venta.getPorcentajeIva());
        valores.put("iva", venta.getIva());
        valores.put("total", venta.getTotal());
        return valores;
    }
}
