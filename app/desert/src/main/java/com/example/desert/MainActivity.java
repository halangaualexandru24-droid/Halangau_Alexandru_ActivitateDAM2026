package com.example.desert;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static DesertDatabase database;
    private ListView lvDeserturi;
    private Button btnAdauga, btnCauta;
    private EditText etCauta;

    private List<Desert> listaDeserturi = new ArrayList<>();
    private ArrayAdapter<Desert> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvDeserturi = findViewById(R.id.lvDeserturi);
        btnAdauga = findViewById(R.id.btnAdauga);
        btnCauta = findViewById(R.id.btnCauta);
        etCauta = findViewById(R.id.etCauta);

        database = Room.databaseBuilder(
                this,
                DesertDatabase.class,
                "DesertDatabase"
        ).allowMainThreadQueries().build();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listaDeserturi
        );
        lvDeserturi.setAdapter(adapter);
        btnAdauga.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AdaugaDesertActivity.class);
                startActivity(intent);
            }
        });

        btnCauta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String denumire = etCauta.getText().toString().trim();
                Desert gasit = database.desertDAO().getDesertByDenumire(denumire);
                if (gasit != null) {
                    Toast.makeText(MainActivity.this, "Gasit: " + gasit.toString(), Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Nu s a gasit desertul", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        listaDeserturi.clear();
        listaDeserturi.addAll(database.desertDAO().getAllDeserturi());
        adapter.notifyDataSetChanged();
    }
}