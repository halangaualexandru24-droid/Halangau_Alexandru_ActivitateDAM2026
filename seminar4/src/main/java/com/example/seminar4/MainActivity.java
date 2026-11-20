package com.example.seminar4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_CODE_ADAUGA = 101;
    private ArrayList<Haina> listaHaine = new ArrayList<>();
    private TextView tvRezultatHaina;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvRezultatHaina = findViewById(R.id.tvRezultatHaina);
    }

    @SuppressWarnings("deprecation")
    public void deschideAdaugare(View view) {
        Intent intent = new Intent(this, AdaugaHainaActivity.class);
        startActivityForResult(intent, REQUEST_CODE_ADAUGA);
    }

    public void deschideAfisare(View view) {
        Intent intent = new Intent(this, AfisareHaineActivity.class);
        intent.putExtra("lista_haine", listaHaine);
        startActivity(intent);
    }

    @Override
    @SuppressWarnings("deprecation")
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_ADAUGA && resultCode == RESULT_OK && data != null) {
            Bundle bundle = data.getExtras();
            if (bundle != null) {
                Haina hainaPrimita = (Haina) bundle.getSerializable("haina_creata");
                if (hainaPrimita != null) {
                    listaHaine.add(hainaPrimita);

                    String textAfisat = "Haină adăugată în listă!\n" + hainaPrimita + "\n\nTotal haine în listă: " + listaHaine.size();
                    tvRezultatHaina.setText(textAfisat);
                    Toast.makeText(this, "Adăugat în listă! Total: " + listaHaine.size(), Toast.LENGTH_SHORT).show();
                }
            }
        }
    }
}
