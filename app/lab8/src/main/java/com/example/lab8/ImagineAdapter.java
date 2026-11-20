package com.example.lab8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class ImagineAdapter extends BaseAdapter {
    private Context context;
    private int layoutResource;
    private List<ImaginiDomeniu> listaImagini;

    public ImagineAdapter(Context context, int layoutResource, List<ImaginiDomeniu> listaImagini) {
        this.context = context;
        this.layoutResource = layoutResource;
        this.listaImagini = listaImagini;
    }

    @Override
    public int getCount() {
        return listaImagini.size();
    }

    @Override
    public Object getItem(int position) {
        return listaImagini.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(layoutResource, parent, false);
        }

        ImaginiDomeniu imagineCurenta = listaImagini.get(position);

        ImageView imgView = convertView.findViewById(R.id.imagineIV);
        TextView textView = convertView.findViewById(R.id.textDescriere);

        imgView.setImageBitmap(imagineCurenta.getImagine());
        textView.setText(imagineCurenta.getTextAfisat());

        return convertView;
    }
}