package com.example.projet_session_f;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        MenuItem m1 = menu.add(Menu.NONE,Menu.FIRST,0,"Les Cadeux");

        return true;
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getItemId()) {

            case Menu.FIRST :
                Intent i2 = new Intent(MainActivity2.this, MesCadeaux.class);
                startActivity(i2);
                break;
        }
        return true;
    }
}