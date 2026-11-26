package com.example.electrohogar.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.electrohogar.R;
import com.example.electrohogar.model.Venta;
import com.example.electrohogar.util.Formato;

import java.util.List;

public class VentaAdapter extends ArrayAdapter<Venta> {

    public VentaAdapter(Context contexto, List<Venta> ventas) {
        super(contexto, 0, ventas);
    }

    @NonNull
    @Override
    public View getView(int posicion, View vista, @NonNull ViewGroup padre) {
        if (vista == null) {
            vista = LayoutInflater.from(getContext()).inflate(R.layout.item_lista, padre, false);
        }
        Venta v = getItem(posicion);
        ((TextView) vista).setText(getContext().getString(R.string.item_venta, v.getFactura(), v.getFecha(),
                v.getClienteNombre(), v.getClienteDocumento(), v.getNombreProducto(), v.getCodigoProducto(),
                v.getCantidad(), Formato.moneda(v.getPrecioUnitario()), Formato.moneda(v.getSubtotal()),
                v.getPorcentajeDescuento(), Formato.moneda(v.getDescuento()),
                v.getPorcentajeIva(), Formato.moneda(v.getIva()), Formato.moneda(v.getTotal())));
        return vista;
    }
}
