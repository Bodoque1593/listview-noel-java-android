package com.example.projet_session_f;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class EnfantsArrayAdapter extends ArrayAdapter<Enfant> {

    private Context ctx;
    private int resource;
    private ArrayList<Enfant> enfants;

    public EnfantsArrayAdapter(@NonNull Context ctx, int resource, @NonNull List<Enfant> objects) {
        super(ctx, resource, objects);
        this.ctx = ctx;
        this.resource = resource;
        this.enfants = new ArrayList<>(objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(ctx);
            convertView = inflater.inflate(resource, parent, false);
        }
        Enfant enfant = enfants.get(position);
        TextView nom = convertView.findViewById(R.id.editnommodificar);
        TextView prenom = convertView.findViewById(R.id.editprenommodificar);
        TextView age = convertView.findViewById(R.id.editagemodificar);
        TextView ville = convertView.findViewById(R.id.editvillemodificar);
        TextView pays = convertView.findViewById(R.id.editpaysmodificar);
        TextView nomUtilisateur = convertView.findViewById(R.id.editnomutilmodificar);
        TextView motUtilisateur = convertView.findViewById(R.id.editmotalert1);

        if (enfant != null) {
            nom.setText(enfant.getNom());
            prenom.setText(enfant.getPrenom());
            age.setText(String.valueOf(enfant.getAge())); // Convertir a String
            ville.setText(enfant.getVille());
            pays.setText(enfant.getPays());
            nomUtilisateur.setText(enfant.getNomUtl());
            motUtilisateur.setText(enfant.getMotPass());
        }

        return convertView;
    }
}
