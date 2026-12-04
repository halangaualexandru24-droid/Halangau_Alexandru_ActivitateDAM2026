package com.example.desert;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AdaugaDesertActivity extends AppCompatActivity {

    private EditText etDenumire, etCalorii;
    private Button btnSalveaza;
    private DesertDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adauga_desert);
        etDenumire = findViewById(R.id.etDenumire);
        etCalorii = findViewById(R.id.etCalorii);
        btnSalveaza = findViewById(R.id.btnSalveaza);
        database = Room.databaseBuilder(
                this,
                DesertDatabase.class,
                "DesertDatabase"
        ).allowMainThreadQueries().build();

        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String denumire = etDenumire.getText().toString().trim();
                String caloriiText = etCalorii.getText().toString().trim();

                if (denumire.isEmpty() || caloriiText.isEmpty()) {
                    Toast.makeText(AdaugaDesertActivity.this, "Compelteaza toate campurile", Toast.LENGTH_SHORT).show();
                    return;
                }
                double calorii = Double.parseDouble(caloriiText);
                Desert desert = new Desert(denumire, calorii);
                database.desertDAO().insertDesert(desert);
                Toast.makeText(AdaugaDesertActivity.this, "Desertul a fost salvat in bd", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}