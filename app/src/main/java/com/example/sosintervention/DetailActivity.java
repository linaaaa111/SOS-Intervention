package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;
import android.net.Uri;
import android.widget.Button;
import android.widget.Toast;

public class DetailActivity extends AppCompatActivity {

    private String nom, specialite, tel, email;
    private double lat, lng;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // nekhdo fel infoet men MainActivity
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

        // naffichiw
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
        // Appeler : n7ellou composeur mta3 telephone
        ((Button) findViewById(R.id.btnAppeler)).setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_DIAL,
                    Uri.parse("tel:" + tel));

            lancerSecurise(i, "Aucune application d'appel disponible");
        });

// Localiser : n7ellou localisation mta3 expert
        ((Button) findViewById(R.id.btnLocaliser)).setOnClickListener(v -> {
            Uri geo = Uri.parse("geo:" + lat + "," + lng
                    + "?q=" + lat + "," + lng
                    + "(" + Uri.encode(nom) + ")");

            lancerSecurise(new Intent(Intent.ACTION_VIEW, geo),
                    "Aucune application de cartographie disponible");
        });
    }
    private void lancerSecurise(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur,
                    Toast.LENGTH_LONG).show();
        }
        // Devis : n7ellou application mail b objet w message
        ((Button) findViewById(R.id.btnDevis)).setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_SENDTO,
                    Uri.parse("mailto:" + email));

            i.putExtra(Intent.EXTRA_SUBJECT,
                    "Demande de devis - " + specialite);

            i.putExtra(Intent.EXTRA_TEXT,
                    "Bonjour " + nom + ",\n\n"
                            + "Je souhaite obtenir un devis pour une intervention de "
                            + specialite
                            + ".\nMerci de me recontacter.\n\n"
                            + "Cordialement,\n" + Cles.SIGNATURE);

            lancerSecurise(i,
                    "Aucune application de messagerie disponible");
        });
    }

}
