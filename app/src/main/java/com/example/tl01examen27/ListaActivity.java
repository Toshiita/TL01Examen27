package com.example.tl01examen27;

import androidx.appcompat.app.*;
import android.os.*;
import android.widget.*;
import android.text.*;
import android.content.*;
import android.net.*;
import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import java.util.*;

public class ListaActivity extends AppCompatActivity {

    ListView listView;
    EditText etBuscar;
    DBHelper db;
    ArrayAdapter<String> adapter;
    ArrayList<Contacto> listaContactos;
    ArrayList<String> listaTexto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        listView = findViewById(R.id.listView);
        etBuscar = findViewById(R.id.etBuscar);

        db = new DBHelper(this);
        cargarLista();

        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s,int i,int i1,int i2){}
            @Override public void afterTextChanged(Editable s){}
            @Override
            public void onTextChanged(CharSequence s,int i,int i1,int i2){
                adapter.getFilter().filter(s);
            }
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            mostrarOpciones(position);
        });
    }

    private void cargarLista(){
        listaContactos = db.listar();
        listaTexto = new ArrayList<>();

        for(Contacto c : listaContactos){
            listaTexto.add(c.getNombre()+" - "+c.getTelefono());
        }

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, listaTexto);
        listView.setAdapter(adapter);
    }

    private void mostrarOpciones(int position){

        Contacto seleccionado = listaContactos.get(position);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Opciones");

        String[] opciones = {"Llamar","Compartir","Actualizar","Eliminar"};

        builder.setItems(opciones, (dialog, which) -> {

            switch(which){
                case 0: llamar(seleccionado.getTelefono()); break;
                case 1: compartir(seleccionado); break;
                case 2: actualizarContacto(seleccionado); break;
                case 3:
                    db.eliminar(seleccionado.getId());
                    cargarLista();
                    break;
            }
        });

        builder.show();
    }

    private void llamar(String telefono){

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Llamar");
        builder.setMessage("¿Desea llamar a " + telefono + "?");

        builder.setPositiveButton("Sí", (d,w)->{

            if(ActivityCompat.checkSelfPermission(this,
                    Manifest.permission.CALL_PHONE)
                    != PackageManager.PERMISSION_GRANTED){

                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.CALL_PHONE},1);
                return;
            }

            Intent intent = new Intent(Intent.ACTION_CALL);
            intent.setData(Uri.parse("tel:" + telefono));
            startActivity(intent);
        });

        builder.setNegativeButton("No",null);
        builder.show();
    }

    private void compartir(Contacto c){
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT,
                "Nombre: "+c.getNombre()+
                        "\nTeléfono: "+c.getTelefono()+
                        "\nNota: "+c.getNota());
        startActivity(Intent.createChooser(intent,"Compartir"));
    }

    private void actualizarContacto(Contacto c){

        Intent intent = new Intent(this, ActualizarActivity.class);
        intent.putExtra("id", c.getId());
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarLista();
    }
}