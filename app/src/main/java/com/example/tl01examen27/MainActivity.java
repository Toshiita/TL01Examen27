package com.example.tl01examen27;

import androidx.appcompat.app.*;
import android.os.*;
import android.widget.*;
import android.view.*;
import android.content.*;

public class MainActivity extends AppCompatActivity {

    Spinner spPais;
    EditText etNombre, etTelefono, etNota;
    Button btnGuardar, btnLista;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spPais = findViewById(R.id.spPais);
        etNombre = findViewById(R.id.etNombre);
        etTelefono = findViewById(R.id.etTelefono);
        etNota = findViewById(R.id.etNota);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnLista = findViewById(R.id.btnLista);

        db = new DBHelper(this);

        String[] paises = {"Honduras (504)", "Guatemala (502)", "El Salvador (503)"};
        spPais.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, paises));

        btnGuardar.setOnClickListener(v -> guardar());

        btnLista.setOnClickListener(v -> {
            startActivity(new Intent(this, ListaActivity.class));
        });
    }

    private void guardar(){
        String pais = spPais.getSelectedItem().toString();
        String nombre = etNombre.getText().toString();
        String telefono = etTelefono.getText().toString();
        String nota = etNota.getText().toString();

        if(nombre.isEmpty()){
            etNombre.setError("Ingrese nombre");
            return;
        }

        if(!telefono.matches("[0-9]{8}")){
            etTelefono.setError("Ingrese 8 números");
            return;
        }

        Contacto c = new Contacto(pais,nombre,telefono,nota);
        db.insertar(c);

        Toast.makeText(this,"Guardado",Toast.LENGTH_SHORT).show();
        etNombre.setText("");
        etTelefono.setText("");
        etNota.setText("");
    }
}