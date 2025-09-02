package com.example.projet_session_f;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private EditText enom1,eprenom1,eage1,epays1,eville1,enomutil1,emotpass1,editmotpassalert1,editutilisateur1;
    private Button confirmer1,login1,btnloginalert11;
    private Context ctx =this;
    private ArrayList<Enfant>stock1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        this.enom1=(EditText)findViewById(R.id.editnomform1);
        this.eprenom1=(EditText)findViewById(R.id.editprenomform1);
        this.eage1=(EditText)findViewById(R.id.editageform1);
        this.epays1=(EditText)findViewById(R.id.editpaysform1);
        this.eville1=(EditText)findViewById(R.id.editvilleform1);
        this.enomutil1=(EditText)findViewById(R.id.editnomutilform1);
        this.emotpass1=(EditText)findViewById(R.id.editmotform1);
        this.confirmer1=(Button)findViewById(R.id.btnconfirmeform1);
        this.stock1 =new ArrayList<>();
        this.login1=(Button)findViewById(R.id.btnloginform1);

        //-----------------------------------------------------------------------------

       confirmer1.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {

               String prenom = eprenom1.getText().toString().trim().toLowerCase();
               String nom = enom1.getText().toString().trim().toLowerCase();
               String pays = epays1.getText().toString().trim().toLowerCase();
               String ville = eville1.getText().toString().trim().toLowerCase();
               String user = enomutil1.getText().toString().trim().toLowerCase();
               String mot =emotpass1.getText().toString().trim().toLowerCase();
               String ageText = eage1.getText().toString().trim().toLowerCase();

               if (ageText.isEmpty()){
                   eage1.setError("remplir");
                   return;
               }

               int age = Integer.parseInt(ageText);
               if(nom.isEmpty()||prenom.isEmpty()||pays.isEmpty()||ville.isEmpty()||user.isEmpty()||mot.isEmpty()) {
                   eprenom1.setError("remplir");
                   enom1.setError("remplir");
                   epays1.setError("remplir");
                   eville1.setError("remplir");
                   eage1.setError("remplir");
                   enomutil1.setError("remplir");
                   emotpass1.setError("remplir");
                   eage1.setError("remplir");
                   return;}


               Enfant nouveauenfant = new Enfant(nom,prenom,age,pays,ville,user,mot);
               CadeauxBD.StockEnfant.add(nouveauenfant);

               Toast.makeText(ctx, "Enfant ajouté", Toast.LENGTH_SHORT).show();
           }
       });

       //----------------------------------------------------------------------------------


        login1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            AlertDialog.Builder login = new AlertDialog.Builder(ctx);
            login.setTitle("Connexion");
            View loginview = getLayoutInflater().inflate(R.layout.alertlogin,null);
            login.setView(loginview);
            btnloginalert11 =(Button)loginview.findViewById(R.id.btnloginalert1);
            editutilisateur1 =(EditText) loginview.findViewById(R.id.editnomutilalert1);
            editmotpassalert1=(EditText) loginview.findViewById(R.id.editmotalert1);



            //-------------------------------------------------------------------
                btnloginalert11.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        String usuario = editutilisateur1.getText().toString().trim();
                        String clave = editmotpassalert1.getText().toString().trim();
                        if(usuario.isEmpty()||clave.isEmpty()){
                            editutilisateur1.setError("Remplir");
                            editmotpassalert1.setError("Remplir");
                            return;
                        }

                        if (usuario.equals(admin.us) && clave.equals(admin.pw)) {
                            Intent intent = new Intent(MainActivity.this, MainActivity2.class);

                            startActivity(intent); //else mande a otra actividad
                                                    }
                        else
                        {
                            boolean validausuario = false;
                            String usuarionuevo = "";
                            String clavenuevo = "";

                            for (Enfant enfant : CadeauxBD.StockEnfant) {
                                if (enfant.getNomUtl().equals(usuario) && enfant.getMotPass().equals(clave)) {
                                    validausuario = true;
                                    usuarionuevo = enfant.getNomUtl();
                                    clavenuevo = enfant.getMotPass();
                                    break;
                                }
                            }
                        if (validausuario) {
                            Intent i = new Intent(MainActivity.this, Accueil.class);
                            i.putExtra("nuevousuarioniño", usuarionuevo);
                            i.putExtra("nuevaclaveniña", clavenuevo);
                            startActivity(i);
                        } else {

                            Toast.makeText(ctx, "Vous devez d'abord vous inscrire", Toast.LENGTH_LONG).show();
                        }
                    }
                }
            });
        login.setPositiveButton("Fermer", (dialog, which) -> dialog.dismiss());
        login.show();
            }
        });
    }
}