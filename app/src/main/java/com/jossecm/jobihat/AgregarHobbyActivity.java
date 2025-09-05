package com.jossecm.jobihat;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AgregarHobbyActivity extends AppCompatActivity {

    private EditText etNombre;
    private Spinner spinnerDificultad;
    private Button btnGuardar;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar_hobby);

        initViews();
        setupSpinner();
        setupClickListeners();

        databaseHelper = new DatabaseHelper(this);
    }

    private void initViews() {
        etNombre = findViewById(R.id.etNombre);
        spinnerDificultad = findViewById(R.id.spinnerDificultad);
        btnGuardar = findViewById(R.id.btnGuardar);
    }

    private void setupSpinner() {
        String[] dificultades = {"Fácil", "Medio", "Difícil"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, dificultades);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDificultad.setAdapter(adapter);
    }

    private void setupClickListeners() {
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarHobby();
            }
        });
    }

    private void guardarHobby() {
        String nombre = etNombre.getText().toString().trim();
        String dificultad = spinnerDificultad.getSelectedItem().toString();

        if (nombre.isEmpty()) {
            Toast.makeText(this, "Por favor ingresa el nombre del hobby", Toast.LENGTH_SHORT).show();
            etNombre.requestFocus();
            return;
        }

        long result = databaseHelper.insertHobby(nombre, dificultad);

        if (result != -1) {
            Toast.makeText(this, "Hobby guardado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            finish(); // Regresar a la actividad anterior
        } else {
            Toast.makeText(this, "Error al guardar el hobby", Toast.LENGTH_SHORT).show();
        }
    }

    private void limpiarCampos() {
        etNombre.setText("");
        spinnerDificultad.setSelection(0);
    }
}
