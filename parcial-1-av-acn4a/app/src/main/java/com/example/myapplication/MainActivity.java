package com.example.myapplication;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private LinearLayout contenedorProductos;
    private Button btnAgregar, btnLimpiar;
    private int contador = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        contenedorProductos = findViewById(R.id.contenedorProductos);
        btnAgregar = findViewById(R.id.btnAgregar);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        // Evento agregar
        btnAgregar.setOnClickListener(v -> {
            agregarProducto("Lente modelo " + contador, "$" + (2500 + contador * 300));
            contador++;
        });

        // Evento limpiar
        btnLimpiar.setOnClickListener(v -> {
            contenedorProductos.removeAllViews();
            contador = 1;
        });
    }

    private void agregarProducto(String nombre, String precio) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.HORIZONTAL);
        item.setPadding(10, 10, 10, 10);

        ImageView img = new ImageView(this);
        img.setImageResource(R.drawable.lente1);
        img.setLayoutParams(new LinearLayout.LayoutParams(200, 200));

        TextView tv = new TextView(this);
        tv.setText(nombre + " - " + precio);
        tv.setTextSize(18f);
        tv.setPadding(20, 0, 0, 0);

        item.addView(img);
        item.addView(tv);

        // Evento de click → detalle
        item.setOnClickListener(v -> mostrarDetalle(nombre, precio));

        contenedorProductos.addView(item);
    }

    private void mostrarDetalle(String nombre, String precio) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(nombre)
                .setMessage("Precio: " + precio + "\nIncluye estuche y limpieza gratuita.")
                .setPositiveButton("OK", null)
                .show();
    }
}
