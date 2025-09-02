package com.example.projet_session_f;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class AjouterCadeux extends AppCompatActivity {

    private EditText nomtoyy,typetoyy,descriptiontoy11,prixtoyy,utilisateurr ;
    private Button confirmertoyy;
    private Context ctx = this;
    private ArrayList<Enfant>stock2;
    private ArrayList<Cadeaux>regaloslista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ajouter_cadeux);


        this.nomtoyy=(EditText)findViewById(R.id.nomtoy);
        this.typetoyy=(EditText)findViewById(R.id.typetoy);
        this.descriptiontoy11=(EditText)findViewById(R.id.descriptiontoy1);
        this.confirmertoyy=(Button)findViewById(R.id.confirmertoy);
        this.utilisateurr=(EditText)findViewById(R.id.utilisateur);
        this.regaloslista = new ArrayList<>();



//----------------------------------------------------------------------------------
        confirmertoyy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nom = nomtoyy.getText().toString().trim().toLowerCase();
                String type = typetoyy.getText().toString().trim().toLowerCase();
                String description = descriptiontoy11.getText().toString().trim().toLowerCase();
                String utilisateur = utilisateurr.getText().toString().trim();

                if (nom.isEmpty()) {
                    nomtoyy.setError("Champ requis");
                    return;
                }

                if(type.isEmpty())
                    {
                    nomtoyy.setError("Champ requis");
                       return; }
                if(description.isEmpty()){
                    descriptiontoy11.setError("Champ Requis");
                }

                if (utilisateur.isEmpty()) {
                    utilisateurr.setError("Veuillez entrer le nom d'utilisateur du propriétaire");
                    return;
                }

                //----------------------------------------------------------------


                Enfant enfant = null;
                for (Enfant e : CadeauxBD.StockEnfant) {
                    if (e.getNomUtl().equals(utilisateur)) {
                        enfant = e;
                        break;
                    }
                }

                if (enfant != null) {
                    Cadeaux nouveaucadeaux = new Cadeaux(nom, type, description, utilisateur);
                    enfant.ajouterCadeau(nouveaucadeaux);
                    regaloslista.add(nouveaucadeaux);
                    enfant.setCadeaux(regaloslista);
                }
                    Toast.makeText(ctx, "Cadeau ajouté avec succès!", Toast.LENGTH_SHORT).show();
                    nomtoyy.setText("");
                    typetoyy.setText("");
                    descriptiontoy11.setText("");
                    utilisateurr.setText("");
                    Toast.makeText(ctx, "Cadeau Ajouté!", Toast.LENGTH_SHORT).show();
                }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem m1 = menu.add(Menu.NONE, Menu.FIRST , 0, "Retourner");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        Intent i1 = new Intent(AjouterCadeux.this, Accueil.class);
        startActivity(i1);
        return true;
    }
}