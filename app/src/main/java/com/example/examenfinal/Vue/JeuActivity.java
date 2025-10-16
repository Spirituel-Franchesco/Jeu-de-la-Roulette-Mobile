package com.example.examenfinal.Vue;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.examenfinal.Modele.Jeu;
import com.example.examenfinal.R;
import java.util.Random;

public class JeuActivity extends AppCompatActivity {
    private EditText txtChoixCouleur;
    private TextView txtResultCouleur;

    private Button btnTirerUneCouleur;
    private Button btnReturnToAccueil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jeu);
        
        txtChoixCouleur = findViewById(R.id.txtChoixCouleur);
        txtResultCouleur = findViewById(R.id.txtResultCouleur);
        btnTirerUneCouleur = findViewById(R.id.btnTirerCouleur);
        btnReturnToAccueil = findViewById(R.id.btnReturnToAccueil);

        btnReturnToAccueil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(JeuActivity.this, AccueilActivity.class);
                startActivity(intent);
            }
        });

        btnTirerUneCouleur.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                jouer();
            }
        });
    }

    private void jouer() {
        String userChoice = txtChoixCouleur.getText().toString().trim().toLowerCase();

        if (!userChoice.equals("rouge") && !userChoice.equals("noir")) {
            txtResultCouleur.setText("Veuillez entrer 'rouge' ou 'noir' uniquement.");
            return;
        }

        String couleurTrouvee;
        int nombre = (int) (Math.random() * 2);
        if (nombre == 0) {
            couleurTrouvee = "rouge";
        } else {
            couleurTrouvee = "noir";
        }

        if (userChoice.equals(couleurTrouvee)) {
            txtResultCouleur.setText("La couleur tirée est : " + couleurTrouvee + " Vous avez gagnez");
        } else {
            txtResultCouleur.setText("La couleur tirée est : " + couleurTrouvee + " Vous avez perdu.");
        }
    }
}