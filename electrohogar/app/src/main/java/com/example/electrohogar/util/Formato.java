package com.example.electrohogar.util;

import java.text.NumberFormat;
import java.util.Locale;

public final class Formato {

    private Formato() {
    }

    public static String moneda(double valor) {
        NumberFormat formato = NumberFormat.getInstance(Locale.forLanguageTag("es-CO"));
        formato.setMaximumFractionDigits(0);
        return "$" + formato.format(valor);
    }
}
