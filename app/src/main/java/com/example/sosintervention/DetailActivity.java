package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    private String nom, specialite, tel, email;
    private double lat, lng;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Recuperation des informations de MainActivity
        Intent in = getIntent();

        nom = in.getStringExtra(Cles.NOM);
        specialite = in.getStringExtra(Cles.SPECIALITE);
        tel = in.getStringExtra(Cles.TEL);
        email = in.getStringExtra(Cles.EMAIL);
        lat = in.getDoubleExtra(Cles.LAT, 0);
        lng = in.getDoubleExtra(Cles.LNG, 0);

        double tarif = in.getDoubleExtra(Cles.TARIF, 0);
        boolean dispo = in.getBooleanExtra(Cles.DISPO, false);
        int pos = in.getIntExtra(Cles.POSITION, 0);
        int total = in.getIntExtra(Cles.TOTAL, 0);

        // Affichage des informations
        ((ImageView) findViewById(R.id.imgDetail))
                .setImageResource(in.getIntExtra(Cles.ICONE, R.drawable.ic_build));

        ((TextView) findViewById(R.id.tvDNom)).setText(nom);

        ((TextView) findViewById(R.id.tvDSpecialite)).setText(specialite);

        ((TextView) findViewById(R.id.tvDRang))
                .setText("Intervenant n°" + pos + " sur " + total);

        ((TextView) findViewById(R.id.tvDTarif))
                .setText(String.format(Locale.FRANCE, "Tarif: %.0f DT/h", tarif));

        ((TextView) findViewById(R.id.tvDTel)).setText("Tél: " + tel);

        ((TextView) findViewById(R.id.tvDEmail)).setText("Email: " + email);

        ((TextView) findViewById(R.id.tvDDispo))
                .setText(dispo ? "* Disponible" : "* Indisponible");

        ((TextView) findViewById(R.id.tvDDispo))
                .setTextColor(dispo ? 0xFF2E7D32 : 0xFFC62828);
    }
}