package com.example.vreme;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private static final String API_KEY = "YOUR_API_KEY";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etOras = findViewById(R.id.etOras);
        Button btnCauta = findViewById(R.id.btnCauta);
        TextView tvRezultat = findViewById(R.id.tvRezultat);

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        btnCauta.setOnClickListener(v -> {
            String oras = etOras.getText().toString().trim();
            if (oras.isEmpty()) {
                Toast.makeText(this, "Intordu un oras.", Toast.LENGTH_SHORT).show();
                return;
            }

            executor.execute(new Runnable() {
                @Override
                public void run() {
                    String link = "https://dataservice.accuweather.com/locations/v1/cities/search?apikey="
                            + API_KEY + "&q=" + oras;

                    try {
                        URL url = new URL(link);
                        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        StringBuilder builder = new StringBuilder("");

                        String linie;
                        while ((linie = reader.readLine()) != null) {
                            builder.append(linie);
                        }
                        reader.close();
                        JSONArray vector = new JSONArray(builder.toString());
                        JSONObject obiect = vector.getJSONObject(0);
                        String cheieOras = obiect.getString("Key");

                        Log.d("VREME", "Cheie oras: " + cheieOras);
                        handler.post(() -> {
                            tvRezultat.setText("Cod oras: " + cheieOras);
                            Toast.makeText(MainActivity.this, "Cheie: " + cheieOras, Toast.LENGTH_SHORT).show();
                        });
                        String linkVreme = "https://dataservice.accuweather.com/forecasts/v1/daily/1day/"
                                + cheieOras + "?apikey=" + API_KEY + "&metric=true";

                        URL urlVreme = new URL(linkVreme);
                        HttpURLConnection connVreme = (HttpURLConnection) urlVreme.openConnection();
                        connVreme.setRequestProperty("Authorization", "Bearer " + API_KEY);
                        BufferedReader readerVreme = new BufferedReader(new InputStreamReader(connVreme.getInputStream()));
                        StringBuilder builderVreme = new StringBuilder();
                        String linieVreme;
                        while ((linieVreme = readerVreme.readLine()) != null) {
                            builderVreme.append(linieVreme);
                        }
                        readerVreme.close();

                        JSONObject raspunsVreme = new JSONObject(builderVreme.toString());
                        JSONArray dailyForecasts = raspunsVreme.getJSONArray("DailyForecasts");
                        JSONObject ziua1 = dailyForecasts.getJSONObject(0);
                        JSONObject temperature = ziua1.getJSONObject("Temperature");
                        double tempMin = temperature.getJSONObject("Minimum").getDouble("Value");
                        double tempMax = temperature.getJSONObject("Maximum").getDouble("Value");

                        handler.post(()->tvRezultat.setText("Minima: " + tempMin + " °C\nMaxima: " + tempMax + " °C"));


                    } catch (Exception e) {
                        e.printStackTrace();
                        handler.post(() -> tvRezultat.setText("Eroare: " + e.getMessage()));
                    }
                }
            });
        });
    }
}