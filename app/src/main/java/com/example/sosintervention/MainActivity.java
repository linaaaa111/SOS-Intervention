package com.example.sosintervention;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private CheckBox cbDispo;
    private EditText etRecherche;
    private TextView tvCompteur;
    private ListView listExperts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cbDispo = findViewById(R.id.cbDispo);
        etRecherche = findViewById(R.id.etRecherche);
        tvCompteur = findViewById(R.id.tvCompteur);
        listExperts = findViewById(R.id.listExperts);
    }
}