package com.example.electrohogar.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.electrohogar.R;
import com.example.electrohogar.model.Producto;
import com.example.electrohogar.util.Formato;

import java.util.List;

public class ProductoAdapter extends ArrayAdapter<Producto> {

    public ProductoAdapter(Context contexto, List<Producto> productos) {
        super(contexto, 0, productos);
    }

    @NonNull
    @Override
    public View getView(int posicion, View vista, @NonNull ViewGroup padre) {
        if (vista == null) {
            vista = LayoutInflater.from(getContext()).inflate(R.layout.item_lista, padre, false);
        }
        Producto p = getItem(posicion);
        ((TextView) vista).setText(getContext().getString(R.string.item_producto, p.getCodigo(), p.getNombre(),
                p.getDescripcion(), p.getCategoria(), p.getMarca(), Formato.moneda(p.getPrecio()), p.getCantidad()));
        return vista;
    }
}
