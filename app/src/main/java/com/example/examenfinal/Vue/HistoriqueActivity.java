package com.example.examenfinal.Vue;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.example.examenfinal.Modele.AccesLocal;
import com.example.examenfinal.Modele.Jeu;
import com.example.examenfinal.R;

import java.util.List;

public class HistoriqueActivity extends AppCompatActivity {

    private TextView histoView;
    private AccesLocal accesLocal;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historique);

        histoView = findViewById(R.id.histoView);
        accesLocal = new AccesLocal(this);
        historique();
    }

    private void historique() {
        List<Jeu> jeux = accesLocal.afficher();
        for(Jeu jeu : jeux) {
            histoView.append(jeu.toString() + "\n");
        }
    }
}