package com.example.seminarlab4ex;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.switchmaterial.SwitchMaterial;

public class AdaugaHainaAiActivity extends AppCompatActivity {

    private EditText etDenumire;
    private EditText etPret;
    private Spinner spMarime;
    private CheckBox cbDisponibila;
    private SwitchMaterial swSustenabila;
    private RadioGroup rgGen;
    private RatingBar rbRating;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_haina_ai);

        etDenumire = findViewById(R.id.etDenumireAi);
        etPret = findViewById(R.id.etPretAi);
        spMarime = findViewById(R.id.spMarimeAi);
        cbDisponibila = findViewById(R.id.cbDisponibilaAi);
        swSustenabila = findViewById(R.id.swSustenabilaAi);
        rgGen = findViewById(R.id.rgGenAi);
        rbRating = findViewById(R.id.rbRatingAi);

        String[] marimi = {"S", "M", "L", "XL", "XXL"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, marimi);
        spMarime.setAdapter(adapter);
    }

    public void salveazaHainaAi(View view) {
        String denumire = etDenumire.getText().toString().trim();
        String pretText = etPret.getText().toString().trim();

        if (denumire.isEmpty() || pretText.isEmpty()) {
            Toast.makeText(this, "Completați denumirea și prețul!", Toast.LENGTH_SHORT).show();
            return;
        }

        double pret = Double.parseDouble(pretText);
        String marime = spMarime.getSelectedItem().toString();
        boolean esteDisponibila = cbDisponibila.isChecked();
        boolean esteSustenabila = swSustenabila.isChecked();

        int idGenSelectat = rgGen.getCheckedRadioButtonId();
        RadioButton rbGen = findViewById(idGenSelectat);
        String gen = (rbGen != null) ? rbGen.getText().toString() : "Masculin";

        float rating = rbRating.getRating();

        Haina haina = new Haina(denumire, marime, pret, esteDisponibila, esteSustenabila, gen, rating);

        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putSerializable("haina_creata", haina);
        intent.putExtras(bundle);

        setResult(RESULT_OK, intent);
        finish();
    }
}
