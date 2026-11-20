package com.example.lab8;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class haina extends AppCompatActivity {

    List<Bitmap> imagini = new ArrayList<>();
    List<ImaginiDomeniu> lista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_haina);

        List<String> linkuriImagini = new ArrayList<>();
        linkuriImagini.add("https://rompiele.ro/web_continut/poze/mari/haina-dama-matlasata-143-1.jpg");
        linkuriImagini.add("https://intreumerase.ro/cdn/shop/files/poze_143.jpg");
        linkuriImagini.add("https://www.agrafa.ro/uploads/images/product/3/AGR07453-06_1.jpg");
        linkuriImagini.add("https://static.glami.ro/img/228x298be/580838243.jpg");
        linkuriImagini.add("https://c.cdnmp.net/846916914/p/l/7/pardesiu-bej-cu-cordon-si-revere-din-stofa-groasa-elada~1207137.jpg\n");

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(new Runnable() {
            @Override
            public void run() {
                for (String link : linkuriImagini) {
                    HttpURLConnection con = null;
                    try {
                        URL url = new URL(link);
                        con = (HttpURLConnection) url.openConnection();
                        InputStream is = con.getInputStream();
                        imagini.add(BitmapFactory.decodeStream(is));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lista = new ArrayList<>();
                        lista.add(new ImaginiDomeniu("La multi ani", imagini.get(0), "https://ro.wikipedia.org/wiki/Hain%C4%83"));
                        lista.add(new ImaginiDomeniu("Happy anniversary", imagini.get(1), "https://ro.wikipedia.org/wiki/P%C4%83l%C4%83rie"));

                        ListView lv = findViewById(R.id.imagini);
                        ImagineAdapter adapter = new ImagineAdapter(getApplicationContext(), R.layout.imagine_layout, lista);
                        lv.setAdapter(adapter);
                    }
                });
            }
        });

        ListView lv = findViewById(R.id.imagini);
        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent it = new Intent(getApplicationContext(), WebViewActivity.class);
                it.putExtra("link", lista.get(i).getLink());
                startActivity(it);
            }
        });
    }
}