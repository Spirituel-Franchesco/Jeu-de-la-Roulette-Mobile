package com.example.examenfinal.Controleur;

import android.content.Context;

import com.example.examenfinal.Modele.AccesLocal;
import com.example.examenfinal.Modele.CalculJeu;
import com.example.examenfinal.Modele.Jeu;

public class Controle implements CalculJeu {
    private static Controle instance = null;
    private static Jeu jeux;
    private static AccesLocal accesLocal;

    private Controle() {
    }

    public static final Controle getInstance(Context contexte) {
        if (instance == null) {
            Controle.instance = new Controle();
            accesLocal = new AccesLocal(contexte);
        }
        return Controle.instance;
    }

    public void creerProposition(String datekey, String couleurChoisie, String couleurTrouvee){
        jeux = new Jeu(datekey, couleurChoisie, couleurTrouvee);
        accesLocal.ajout(jeux);
    }

    public String getTotal() {
        return jeux.getCouleurTrouvee();
    }

    public String getMessage() {
        return jeux.getMessage();
    }

    @Override
    public Double calculTotal(String c, String o) {
        return null;
    }
}
