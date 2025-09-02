package com.example.projet_session_f;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.AdapterView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MesCadeaux extends AppCompatActivity {

    private ListView listaregalos;
    private ArrayList<Cadeaux> stock;
    private ArrayAdapter<Cadeaux> adaptador;
    private CadeauxArrayAdapter cadeauxArrayAdapter;
    private EditText villebuscador, paysbuscador;
    private Button chercherr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mes_cadeaux);

        this.villebuscador = findViewById(R.id.EditBuscarVille);
        this.paysbuscador = findViewById(R.id.EditBuscarcadPays);
        this.chercherr = findViewById(R.id.btnchercher);
        this.listaregalos = findViewById(R.id.listviewcadeux);

        //------------------------------------------------------------------------

        chercherr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String ville = villebuscador.getText().toString().trim().toLowerCase();
                String pays = paysbuscador.getText().toString().trim().toLowerCase();

                ArrayList<Cadeaux> filtrados = new ArrayList<>();
                for (Enfant enfant :CadeauxBD.StockEnfant ) {
                    boolean matchVille = ville.isEmpty() || enfant.getVille().toLowerCase().contains(ville);
                    boolean matchPays = pays.isEmpty() || enfant.getPays().toLowerCase().contains(pays);
                    if (matchVille && matchPays) {
                        filtrados.addAll(enfant.getCadeaux());
                    }
                }
                cadeauxArrayAdapter=new CadeauxArrayAdapter(MesCadeaux.this,R.layout.cadeaux_descrption,filtrados);
                listaregalos.setAdapter(cadeauxArrayAdapter);
            }
        });

    }

    //------------------------------------------------------------------------------------



    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem m1 = menu.add(Menu.NONE, Menu.FIRST, 0, "Retourner");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == Menu.FIRST) {
            Intent i1 = new Intent(MesCadeaux.this, MainActivity2.class);
            startActivity(i1);
        }
        return true;
    }
}
