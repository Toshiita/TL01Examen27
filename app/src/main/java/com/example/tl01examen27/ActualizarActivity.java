package com.example.tl01examen27;

import androidx.appcompat.app.*;
import android.os.*;
import android.widget.*;

public class ActualizarActivity extends AppCompatActivity {

    EditText etNombre, etTelefono, etNota;
    Button btnActualizar;
    DBHelper db;
    int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actualizar);

        etNombre = findViewById(R.id.etNombre);
        etTelefono = findViewById(R.id.etTelefono);
        etNota = findViewById(R.id.etNota);
        btnActualizar = findViewById(R.id.btnActualizar);

        db = new DBHelper(this);

        id = getIntent().getIntExtra("id", -1);

        Contacto c = db.obtenerPorId(id);

        if(c != null){
            etNombre.setText(c.getNombre());
            etTelefono.setText(c.getTelefono());
            etNota.setText(c.getNota());
        }

        btnActualizar.setOnClickListener(v -> {

            Contacto nuevo = new Contacto();
            nuevo.setId(id);
            nuevo.setNombre(etNombre.getText().toString());
            nuevo.setTelefono(etTelefono.getText().toString());
            nuevo.setNota(etNota.getText().toString());
            nuevo.setPais("Actualizado");

            db.actualizar(nuevo);
            finish();
        });
    }
}