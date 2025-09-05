package com.jossecm.jobihat;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditarHobbyActivity extends AppCompatActivity {

    private EditText etNombre;
    private Spinner spinnerDificultad;
    private Button btnActualizar;
    private DatabaseHelper databaseHelper;
    private int hobbyId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_hobby);

        initViews();
        setupSpinner();
        loadHobbyData();
        setupClickListeners();

        databaseHelper = new DatabaseHelper(this);
    }

    private void initViews() {
        etNombre = findViewById(R.id.etNombre);
        spinnerDificultad = findViewById(R.id.spinnerDificultad);
        btnActualizar = findViewById(R.id.btnActualizar);
    }

    private void setupSpinner() {
        String[] dificultades = {"Fácil", "Medio", "Difícil"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, dificultades);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDificultad.setAdapter(adapter);
    }

    private void loadHobbyData() {
        hobbyId = getIntent().getIntExtra("HOBBY_ID", -1);
        String nombre = getIntent().getStringExtra("HOBBY_NOMBRE");
        String dificultad = getIntent().getStringExtra("HOBBY_DIFICULTAD");

        if (hobbyId == -1) {
            Toast.makeText(this, "Error al cargar los datos del hobby", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        etNombre.setText(nombre);

        // Seleccionar la dificultad actual en el spinner
        String[] dificultades = {"Fácil", "Medio", "Difícil"};
        for (int i = 0; i < dificultades.length; i++) {
            if (dificultades[i].equals(dificultad)) {
                spinnerDificultad.setSelection(i);
                break;
            }
        }
    }

    private void setupClickListeners() {
        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                actualizarHobby();
            }
        });
    }

    private void actualizarHobby() {
        String nombre = etNombre.getText().toString().trim();
        String dificultad = spinnerDificultad.getSelectedItem().toString();

        if (nombre.isEmpty()) {
            Toast.makeText(this, "Por favor ingresa el nombre del hobby", Toast.LENGTH_SHORT).show();
            etNombre.requestFocus();
            return;
        }

        int result = databaseHelper.updateHobby(hobbyId, nombre, dificultad);

        if (result > 0) {
            Toast.makeText(this, "Hobby actualizado exitosamente", Toast.LENGTH_SHORT).show();
            finish(); // Regresar a la actividad anterior
        } else {
            Toast.makeText(this, "Error al actualizar el hobby", Toast.LENGTH_SHORT).show();
        }
    }
}
