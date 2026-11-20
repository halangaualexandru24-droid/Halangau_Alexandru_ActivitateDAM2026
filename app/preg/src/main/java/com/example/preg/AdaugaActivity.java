package com.example.preg;

import static android.app.Activity.RESULT_OK;
import static android.provider.Settings.System.getString;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga);

        }
    }
    public void salveazaTableta(View view){
        EditText etId = findViewById(R.id.Halangau_Alexandru_id);
        Spinner spModel = findViewById(R.id.Halangau_Alexandru_model);
        EditText etSpatiu = findViewById(R.id.Halangau_Alexandru_spatiu);
        CheckBox cbSim = findViewById(R.id.Halangau_Alexandru_sim);

        if (etId.getText().toString().isEmpty()) {
            etId.setError(getString(R.string.eroare_campuri));
            return;
        }
        if (etSpatiu.getText().toString().isEmpty()) {
            etSpatiu.setError(getString(R.string.eroare_campuri));
            return;
        }
        int id = Integer.parseInt(etId.getText().toString());
        String model = spModel.getSelectedItem().toString();
        int spatiu = Integer.parseInt(etSpatiu.getText().toString());
        boolean sim = cbSim.isChecked();

        Tableta tableta = new Tableta(id, model, spatiu, sim);
        Bundle bundle = new Bundle();
        bundle.putParcelable("tableta_creata", tableta);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        setResult(RESULT_OK, intent);
        finish();


    }
}