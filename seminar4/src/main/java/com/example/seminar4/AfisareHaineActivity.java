package com.example.seminar4;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class AfisareHaineActivity extends AppCompatActivity {

    private ListView lvHaine;

    @Override
    @SuppressWarnings("unchecked")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_afisare_haine);

        lvHaine = findViewById(R.id.lvHaine);

        ArrayList<Haina> listaHaine = (ArrayList<Haina>) getIntent().getSerializableExtra("lista_haine");

        if (listaHaine == null) {
            listaHaine = new ArrayList<>();
        }

        ArrayAdapter<Haina> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaHaine);
        lvHaine.setAdapter(adapter);
    }
}
