package com.example.electrohogar.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BaseDatos extends SQLiteOpenHelper {

    public static final String NOMBRE = "electrohogar.db";
    public static final String T_USUARIOS = "usuarios";
    public static final String T_PRODUCTOS = "productos";
    public static final String T_VENTAS = "ventas";
    public static final String ROL_ADMIN = "administrador";
    public static final String ROL_VENDEDOR = "vendedor";

    private static final int VERSION = 2;
    private static BaseDatos instancia;

    public static synchronized BaseDatos obtener(Context contexto) {
        if (instancia == null) {
            instancia = new BaseDatos(contexto.getApplicationContext());
        }
        return instancia;
    }

    private BaseDatos(Context contexto) {
        super(contexto, NOMBRE, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + T_USUARIOS + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "usuario TEXT NOT NULL UNIQUE, "
                + "contrasena TEXT NOT NULL, "
                + "rol TEXT NOT NULL)");

        db.execSQL("CREATE TABLE " + T_PRODUCTOS + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "codigo TEXT NOT NULL UNIQUE, "
                + "nombre TEXT NOT NULL, "
                + "descripcion TEXT NOT NULL DEFAULT '', "
                + "categoria TEXT NOT NULL, "
                + "marca TEXT NOT NULL, "
                + "precio REAL NOT NULL, "
                + "cantidad INTEGER NOT NULL)");

        db.execSQL("CREATE TABLE " + T_VENTAS + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "factura INTEGER NOT NULL, "
                + "fecha TEXT NOT NULL, "
                + "cliente_nombre TEXT NOT NULL DEFAULT '', "
                + "cliente_documento TEXT NOT NULL DEFAULT '', "
                + "codigo_producto TEXT NOT NULL, "
                + "nombre_producto TEXT NOT NULL, "
                + "cantidad INTEGER NOT NULL, "
                + "precio_unitario REAL NOT NULL, "
                + "subtotal REAL NOT NULL, "
                + "porcentaje_descuento INTEGER NOT NULL DEFAULT 0, "
                + "descuento REAL NOT NULL, "
                + "porcentaje_iva INTEGER NOT NULL DEFAULT 0, "
                + "iva REAL NOT NULL DEFAULT 0, "
                + "total REAL NOT NULL)");

        crearUsuario(db, "kener", "javes", ROL_ADMIN);
        crearUsuario(db, "vendedor", "vendedor123", ROL_VENDEDOR);

        crearProducto(db, "TV-01", "Televisor LG 55", "Televisor LED 55 pulgadas 4K con Smart TV", "Televisores", "LG", 1500000, 10);
        crearProducto(db, "NE-01", "Nevera Samsung 300L", "Nevera no frost de 300 litros con dispensador", "Neveras", "Samsung", 2200000, 6);
        crearProducto(db, "LA-01", "Lavadora Whirlpool 18kg", "Lavadora de carga superior de 18 kg", "Lavadoras", "Whirlpool", 1800000, 8);
        crearProducto(db, "MI-01", "Microondas Oster", "Microondas de 20 litros con grill", "Microondas", "Oster", 450000, 12);
        crearProducto(db, "OT-01", "Licuadora Oster", "Licuadora de 600 W con vaso de vidrio", "Otras", "Oster", 180000, 15);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int versionAnterior, int versionNueva) {
        if (versionAnterior < 2) {
            db.execSQL("ALTER TABLE " + T_PRODUCTOS + " ADD COLUMN descripcion TEXT NOT NULL DEFAULT ''");
            db.execSQL("ALTER TABLE " + T_VENTAS + " ADD COLUMN cliente_nombre TEXT NOT NULL DEFAULT ''");
            db.execSQL("ALTER TABLE " + T_VENTAS + " ADD COLUMN cliente_documento TEXT NOT NULL DEFAULT ''");
            db.execSQL("ALTER TABLE " + T_VENTAS + " ADD COLUMN porcentaje_descuento INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE " + T_VENTAS + " ADD COLUMN porcentaje_iva INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE " + T_VENTAS + " ADD COLUMN iva REAL NOT NULL DEFAULT 0");
        }
    }

    private void crearUsuario(SQLiteDatabase db, String usuario, String contrasena, String rol) {
        ContentValues valores = new ContentValues();
        valores.put("usuario", usuario);
        valores.put("contrasena", contrasena);
        valores.put("rol", rol);
        db.insert(T_USUARIOS, null, valores);
    }

    private void crearProducto(SQLiteDatabase db, String codigo, String nombre, String descripcion,
                               String categoria, String marca, double precio, int cantidad) {
        ContentValues valores = new ContentValues();
        valores.put("codigo", codigo);
        valores.put("nombre", nombre);
        valores.put("descripcion", descripcion);
        valores.put("categoria", categoria);
        valores.put("marca", marca);
        valores.put("precio", precio);
        valores.put("cantidad", cantidad);
        db.insert(T_PRODUCTOS, null, valores);
    }
}
