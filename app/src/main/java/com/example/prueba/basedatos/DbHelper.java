package com.example.prueba.basedatos;

import android.content.Context;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DbHelper extends SQLiteOpenHelper {
    private static final int DB_VERSION = 2;
    private static final String DATABASE_NOMBRE = "agenda.db";
    public static final String TABLE_CONTACTOS = "t_contactos";
    // Columnas
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NOMBRE = "nombre";
    public static final String COLUMN_TELEFONO = "telefono";
    public static final String COLUMN_DIRECCION = "direccion";
    public static final String COLUMN_CORREO = "email";


    public DbHelper(@Nullable Context context) {
        super(context, DATABASE_NOMBRE, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_CONTACTOS + " (id INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT NOT NULL, telefono TEXT, direccion TEXT, email TEXT)");
   // onUpgrade(DATABASE_NOMBRE,null, 2   );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONTACTOS);
        onCreate(db);
    }

    // Insertar un contacto
   public long addContact(String nombre, String telefono, String direccion, String email) {
       SQLiteDatabase db = this.getWritableDatabase();

       ContentValues values = new ContentValues();
       values.put(COLUMN_NOMBRE, nombre);
       values.put(COLUMN_TELEFONO, telefono);
       values.put(COLUMN_DIRECCION, direccion);
       values.put(COLUMN_CORREO, email);

       // Inserta el contacto y guarda el resultado
       long resultado = db.insert(TABLE_CONTACTOS, null, values);

     //  db.close();

       return resultado; // Devuelve el id insertado o -1 si hubo error
   }


}
