package com.example.examenfinal.Modele;

public class Jeu {
    private String couleurTrouvee;
    private String couleurChoisie;
    private String dateKey;
    private String message;

    public Jeu(String dateKey, String couleurTrouvee, String couleurChoisie,  String message) {
        this.couleurTrouvee = couleurTrouvee;
        this.couleurChoisie = couleurChoisie;
        this.dateKey = dateKey;
    }

    public Jeu(String string, String string1) {
    }

    public Jeu(String datekey, String couleurChoisie, String couleurTrouvee) {
    }


    public String getCouleurTrouvee() {
        return couleurTrouvee;
    }

    public String getCouleurChoisie() {
        return couleurChoisie;
    }

    public String getMessage() {
        this.message = "La couleur tirée est :" +getCouleurTrouvee() ;
        return message;
    }

    @Override
    public String toString() {
        return "--" + String.format(  " Couleur  " + getCouleurChoisie()) + " tirée le " + getDatekey();
    }

    private String getDatekey() {
        return dateKey;
    }
}
