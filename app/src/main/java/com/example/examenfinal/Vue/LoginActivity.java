package com.example.examenfinal.Vue;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.google.android.material.snackbar.Snackbar;
import android.widget.Toast;

import com.example.examenfinal.R;

public class LoginActivity extends AppCompatActivity {

    private EditText txtName;
    private EditText txtPassword;
    private Button btnConnexionToAccueil;
    private View linearLayout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        liaison();

        btnConnexionToAccueil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                connexion();
            }
        });
    }

    private void connexion() {
        String username = txtName.getText().toString().trim();
        String password = txtPassword.getText().toString().trim();

        if (username.equals("Osullivan") && password.equals("Osullivan 2022")) {
            Intent intent = new Intent(LoginActivity.this, AccueilActivity.class);
            startActivity(intent);
        } else {

            Snackbar snackbar1 = Snackbar.make(linearLayout, " Crédentiels invalides.", Snackbar.LENGTH_LONG);
            snackbar1.show();        }
    }

    private void liaison() {
        txtName = findViewById(R.id.txtName);
        txtPassword = findViewById(R.id.txtPassword);
        btnConnexionToAccueil = findViewById(R.id.btnConnexionToAccueil);
        linearLayout = findViewById(R.id.linearLayout);

    }
}