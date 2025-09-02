package com.example.projet_session_f;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class Accueil extends AppCompatActivity {

    private EditText editnommod, editprenommod, editagemod, editpaysmod, editvillemod;
    private EditText editnomutilmod, editmotmod;
    private Button btnconfirmarrmodificarr;
    private String usuarioLogueado; // Variable global para guardar el usuario logueado
    private Enfant enfantLogue;    // Variable global para almacenar el usuario actual


    //--------------------------------------------------------------------------------

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accueil);

        usuarioLogueado = getIntent().getStringExtra("nuevousuarioniño");
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
       MenuItem m1 =  menu.add(Menu.NONE, Menu.FIRST, 0, "Mon Compte");
        MenuItem m2 = menu.add(Menu.NONE, Menu.FIRST + 1, 1, "Ajouter Cadeux");
        MenuItem m3 = menu.add(Menu.NONE,Menu.FIRST+2,2,"Les Cadeaux");
        MenuItem m4 =  menu.add(Menu.NONE, Menu.FIRST + 3, 3, "Se Déconnecter");

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case Menu.FIRST:
                mostrarDialogoModificacion();
                break;

            case Menu.FIRST + 1:
                Intent i1 = new Intent(Accueil.this, AjouterCadeux.class);
                startActivity(i1);
                break;

            case Menu.FIRST + 2:
                Intent i2 = new Intent(Accueil.this, MesCadeaux.class);
                startActivity(i2);
                break;
            case Menu.FIRST + 3:
                logout();
                break;
        }
        return true;
    }

    //-----------------------------------------------------------------------------

    private void mostrarDialogoModificacion() {

        AlertDialog.Builder modi = new AlertDialog.Builder(this);
        modi.setTitle("Mon Compte");
        View modificationView = getLayoutInflater().inflate(R.layout.form_modi, null);
        modi.setView(modificationView);

        editagemod = modificationView.findViewById(R.id.editagemodificar);
        editnommod = modificationView.findViewById(R.id.editnommodificar);
        editprenommod = modificationView.findViewById(R.id.editprenommodificar);
        editpaysmod = modificationView.findViewById(R.id.editpaysmodificar);
        editvillemod = modificationView.findViewById(R.id.editvillemodificar);
        editnomutilmod = modificationView.findViewById(R.id.editnomutilmodificar);
        editmotmod = modificationView.findViewById(R.id.editmotmodificar);
        btnconfirmarrmodificarr = modificationView.findViewById(R.id.btnconfirmemodificar);
        enfantLogue = null;
        for (Enfant enfant : CadeauxBD.StockEnfant) {
            if (enfant.getNomUtl().equals(usuarioLogueado)) {
                enfantLogue = enfant;
                break;
            }
        }
        if (enfantLogue != null) {

            editagemod.setText(String.valueOf(enfantLogue.getAge()));
            editnommod.setText(enfantLogue.getNom());
            editprenommod.setText(enfantLogue.getPrenom());
            editpaysmod.setText(enfantLogue.getPays());
            editvillemod.setText(enfantLogue.getVille());
            editnomutilmod.setText(enfantLogue.getNomUtl());
            editmotmod.setText(enfantLogue.getMotPass());
        } else {
            Toast.makeText(this, "Utilisateur introuvable", Toast.LENGTH_SHORT).show();
            return;
        }


        //---------------------------------------------------------------------------------

        btnconfirmarrmodificarr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String age = editagemod.getText().toString().trim();
                String nom = editnommod.getText().toString().trim();
                String prenom = editprenommod.getText().toString().trim();
                String pays = editpaysmod.getText().toString().trim();
                String ville = editvillemod.getText().toString().trim();
                String nomutil = editnomutilmod.getText().toString().trim();
                String motmod = editmotmod.getText().toString().trim();

                if (age.isEmpty() || nom.isEmpty() || prenom.isEmpty() || pays.isEmpty() || ville.isEmpty() || nomutil.isEmpty() || motmod.isEmpty()) {
                    Toast.makeText(Accueil.this, "Tous les champs doivent être remplis", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Actualizar los datos del usuario logueado
                enfantLogue.setAge(Integer.parseInt(age));
                enfantLogue.setNom(nom);
                enfantLogue.setPrenom(prenom);
                enfantLogue.setPays(pays);
                enfantLogue.setVille(ville);
                enfantLogue.setNomUtl(nomutil);
                enfantLogue.setMotPass(motmod);

                Toast.makeText(Accueil.this, "Données modifiées avec succès!", Toast.LENGTH_SHORT).show();
            }
        });

        modi.setPositiveButton("Fermer", (dialog, which) -> dialog.dismiss());
        modi.show();
    }

    //-----------------------------------------------------------------------------------


    private void logout() {
        // Regresar a la pantalla de inicio de sesión (MainActivity)
        Intent intent = new Intent(Accueil.this, MainActivity.class);
        startActivity(intent);
        Toast.makeText(this, "Déconnexion réussie", Toast.LENGTH_SHORT).show();
        finish(); // Cierra la actividad actual
    }
}
