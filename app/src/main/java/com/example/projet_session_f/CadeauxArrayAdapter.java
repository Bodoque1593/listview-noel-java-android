package com.example.projet_session_f;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class CadeauxArrayAdapter extends ArrayAdapter<Cadeaux> {

    private Context ctx;
    private int viewcadeau;
    private ArrayList<Cadeaux> listaregalo;

    public CadeauxArrayAdapter(@NonNull Context ctx, int viewcadeau, @NonNull List<Cadeaux> objects)
    {
        super(ctx, viewcadeau, objects);
        this.ctx = ctx;
        this.viewcadeau = viewcadeau;
        this.listaregalo = new ArrayList<>(objects);
        }

    @NonNull
    @Override

    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        LayoutInflater i = LayoutInflater.from(ctx);
        convertView = i.inflate(viewcadeau, parent, false);

        Cadeaux cadeau = listaregalo.get(position);

        TextView nompro = convertView.findViewById(R.id.nombreproductlist1);
        TextView typpro = convertView.findViewById(R.id.tipoproductlist1);
        TextView despro = convertView.findViewById(R.id.descriptionprolist1);
        TextView pripro = convertView.findViewById(R.id.precioproductlist1);
//------------------------------------------------------------------

        nompro.setText(cadeau.getNom());
        typpro.setText("Type:"+cadeau.getType());
        despro.setText("Description:"+cadeau.getDescripption());
        pripro.setText("Utilisateur: "+cadeau.getUtilisateur());



        return  convertView;


    }
}
