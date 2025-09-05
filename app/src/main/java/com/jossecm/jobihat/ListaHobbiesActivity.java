package com.jossecm.jobihat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class ListaHobbiesActivity extends AppCompatActivity implements HobbiesAdapter.OnHobbyListener {

    private RecyclerView recyclerView;
    private HobbiesAdapter adapter;
    private DatabaseHelper databaseHelper;
    private TextView tvEmptyState;
    private FloatingActionButton fabAgregar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_hobbies);

        initViews();
        setupRecyclerView();

        databaseHelper = new DatabaseHelper(this);

        setupClickListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarHobbies();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerViewHobbies);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        fabAgregar = findViewById(R.id.fabAgregar);
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HobbiesAdapter(this);
        recyclerView.setAdapter(adapter);
    }

    private void setupClickListeners() {
        fabAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ListaHobbiesActivity.this, AgregarHobbyActivity.class);
                startActivity(intent);
            }
        });
    }

    private void cargarHobbies() {
        List<Hobby> hobbies = databaseHelper.getAllHobbies();

        if (hobbies.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            tvEmptyState.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            tvEmptyState.setVisibility(View.GONE);
            adapter.setHobbies(hobbies);
        }
    }

    @Override
    public void onEditHobby(Hobby hobby) {
        Intent intent = new Intent(this, EditarHobbyActivity.class);
        intent.putExtra("HOBBY_ID", hobby.getId());
        intent.putExtra("HOBBY_NOMBRE", hobby.getNombre());
        intent.putExtra("HOBBY_DIFICULTAD", hobby.getDificultad());
        startActivity(intent);
    }

    @Override
    public void onDeleteHobby(Hobby hobby) {
        new AlertDialog.Builder(this)
                .setTitle("Confirmar eliminación")
                .setMessage("¿Estás seguro de que deseas eliminar \"" + hobby.getNombre() + "\"?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    databaseHelper.deleteHobby(hobby.getId());
                    cargarHobbies();
                    Toast.makeText(this, "Hobby eliminado", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
