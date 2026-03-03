package com.example.tl01examen27;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "contactos.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE = "contactos";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE + "(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "pais TEXT," +
                "nombre TEXT," +
                "telefono TEXT," +
                "nota TEXT)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public void insertar(Contacto c){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("pais", c.getPais());
        v.put("nombre", c.getNombre());
        v.put("telefono", c.getTelefono());
        v.put("nota", c.getNota());
        db.insert(TABLE,null,v);
        db.close();
    }

    public ArrayList<Contacto> listar(){
        ArrayList<Contacto> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE, null);

        if(cursor.moveToFirst()){
            do{
                Contacto c = new Contacto();
                c.setId(cursor.getInt(0));
                c.setPais(cursor.getString(1));
                c.setNombre(cursor.getString(2));
                c.setTelefono(cursor.getString(3));
                c.setNota(cursor.getString(4));
                lista.add(c);
            }while(cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public void eliminar(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE,"id=?",new String[]{String.valueOf(id)});
        db.close();
    }

    public void actualizar(Contacto c){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("pais", c.getPais());
        v.put("nombre", c.getNombre());
        v.put("telefono", c.getTelefono());
        v.put("nota", c.getNota());
        db.update("contactos", v, "id=?",
                new String[]{String.valueOf(c.getId())});
        db.close();
    }

    public Contacto obtenerPorId(int id){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM contactos WHERE id=?",
                new String[]{String.valueOf(id)});

        if(cursor.moveToFirst()){
            Contacto c = new Contacto();
            c.setId(cursor.getInt(0));
            c.setPais(cursor.getString(1));
            c.setNombre(cursor.getString(2));
            c.setTelefono(cursor.getString(3));
            c.setNota(cursor.getString(4));
            cursor.close();
            return c;
        }
        return null;
    }
}