package com.example.electrohogar.model;

public enum Categoria {
    NEVERAS("Neveras", 10),
    LAVADORAS("Lavadoras", 8),
    TELEVISORES("Televisores", 5),
    MICROONDAS("Microondas", 3),
    OTRAS("Otras", 2);

    private final String nombre;
    private final int descuento;

    Categoria(String nombre, int descuento) {
        this.nombre = nombre;
        this.descuento = descuento;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDescuento() {
        return descuento;
    }

    public static Categoria desdeNombre(String nombre) {
        for (Categoria categoria : values()) {
            if (categoria.nombre.equals(nombre)) {
                return categoria;
            }
        }
        return OTRAS;
    }

    public static String[] nombres() {
        Categoria[] todas = values();
        String[] lista = new String[todas.length];
        for (int i = 0; i < todas.length; i++) {
            lista[i] = todas[i].nombre;
        }
        return lista;
    }
}
