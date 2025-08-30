package com.example.prueba;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.prueba.basedatos.DbHelper;

public class ContactoActivity extends AppCompatActivity {

    private EditText editTextNombre, editTextTelefono, editTextDireccion, editTextCorreo;
    private Button buttonCrearDB, buttonGuardarContacto, buttonRegresarInicio;


    private DbHelper dbHelper;

    @SuppressLint("MissingSuperCall")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacto);

        // Inicializar la base de datos
        dbHelper = new DbHelper(this);

        // Vincular EditTexts
        editTextNombre = findViewById(R.id.editTextNombre);
        editTextTelefono = findViewById(R.id.editTextTelefono);
        editTextDireccion = findViewById(R.id.editTextDireccion);
        editTextCorreo = findViewById(R.id.editTextCorreo);

        // Vincular botones
        buttonCrearDB = findViewById(R.id.buttonCrearDB);
        buttonGuardarContacto = findViewById(R.id.buttonGuardarContacto);
        buttonRegresarInicio = findViewById(R.id.buttonRegresarInicio);

        // Listener para crear la base de datos
        buttonCrearDB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SQLiteDatabase db = dbHelper.getWritableDatabase();
                if (db != null) {
                    Toast.makeText(ContactoActivity.this, "Base de datos preparada.", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ContactoActivity.this, "Error al preparar la base de datos.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Listener para guardar contacto
        buttonGuardarContacto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = editTextNombre.getText().toString();
                String telefono = editTextTelefono.getText().toString();
                String direccion = editTextDireccion.getText().toString();
                String email = editTextCorreo.getText().toString();

                if (nombre.isEmpty() || telefono.isEmpty()) {
                    Toast.makeText(ContactoActivity.this, "Nombre y teléfono son obligatorios.", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Guardar contacto en la base de datos
                long id = dbHelper.addContact(nombre, telefono, direccion, email);
                if (id != -1) {
                    Toast.makeText(ContactoActivity.this, "Contacto guardado.", Toast.LENGTH_SHORT).show();
                    editTextNombre.setText("");
                    editTextTelefono.setText("");
                    editTextDireccion.setText("");
                    editTextCorreo.setText("");
                } else {
                    Toast.makeText(ContactoActivity.this, "Error al guardar contacto.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Listener para regresar al inicio
        buttonRegresarInicio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ContactoActivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // opcional, para cerrar la actividad actual
            }
        });
    }
}
