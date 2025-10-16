package com.example.examenfinal.Modele;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.examenfinal.Outils.MySQLiteOpenHelper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AccesLocal {

    private String dbName = "BoutiqueDB.SQLite";
    private Integer dbVersion = 1;
    private MySQLiteOpenHelper bdAcces;
    private SQLiteDatabase bd;

    public AccesLocal(Context contexte) {
        this.bdAcces = new MySQLiteOpenHelper(contexte, dbName, null, dbVersion);
    }

    public void ajout(Jeu jeu){
        bd = bdAcces.getWritableDatabase();
        String req = " insert into jeu (datekey, couleurChoisie, couleurTrouvee) values ";
        req += "(\"" + new Date().toString() +"\"," + "\"" + jeu.getCouleurChoisie() + "\"" + "," + "\"" + jeu.getCouleurTrouvee() + "\"" +");";
        bd.execSQL(req);
    }

    public List<Jeu> afficher() {
        List<Jeu> jeux = new ArrayList<>();
        bd = bdAcces.getReadableDatabase();
        String req = "select * from proposition";
        Cursor curseur = bd.rawQuery(req, null);
        curseur.moveToFirst();
        while(!curseur.isAfterLast()) {
            Jeu proposition =  new Jeu(curseur.getString(0), curseur.getString(1));
            jeux.add(proposition);

            //Jeu jeu =  new Jeu(curseur.getString(0));
            //jeux.add(jeu);
            curseur.moveToNext();
        }
        curseur.close();
        return jeux;
    }
}
