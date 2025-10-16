package com.example.examenfinal.Vue;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.examenfinal.R;

public class AccueilActivity extends AppCompatActivity {

    private Button btnToJeu;
    private Button btnToHistorique;
    private Button btnToContact;
    private Button btnToDeconnexion;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accueil);

        btnToJeu = findViewById(R.id.btnToJeu);
        btnToHistorique = findViewById(R.id.btnTirerCouleur);
        btnToContact = findViewById(R.id.btnToContact);
        btnToDeconnexion = findViewById(R.id.btnReturnToAccueil);

        btnToJeu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(AccueilActivity.this, JeuActivity.class);
                startActivity(i);
            }
        });

        btnToHistorique.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(AccueilActivity.this, HistoriqueActivity.class);
                startActivity(i);
            }
        });

        btnToContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(AccueilActivity.this, ContactActivity.class);
                startActivity(i);
            }
        });

        btnToDeconnexion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(AccueilActivity.this, LoginActivity.class);
                startActivity(i);
            }
        });
    }
}