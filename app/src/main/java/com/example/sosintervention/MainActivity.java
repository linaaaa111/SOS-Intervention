package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ExpertAdapter adapter;
    private CheckBox cbDispo;
    private EditText etRecherche;
    private TextView tvCompteur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison avec les composants XML
        cbDispo = findViewById(R.id.cbDispo);
        etRecherche = findViewById(R.id.etRecherche);
        tvCompteur = findViewById(R.id.tvCompteur);
        ListView listExperts = findViewById(R.id.listExperts);

        // Nchargiw liste mta3 les experts
        adapter = new ExpertAdapter(this, DataSource.getExperts());
        listExperts.setAdapter(adapter);
        majCompteur();

        // Filtrage selon disponibilite
        cbDispo.setOnCheckedChangeListener(
                (button, checked) -> appliquerFiltre());

        // Recherche dynamique
        etRecherche.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s,
                                          int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s,
                                      int start, int before, int count) {
                appliquerFiltre();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // N7ellou fiche mta3 expert ki na3mlou clic
        listExperts.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Expert e = adapter.getItem(position);

                    if (e == null) return;

                    Intent i = new Intent(
                            MainActivity.this, DetailActivity.class);

                    // Envoi des donnees avec les constantes de Cles
                    i.putExtra(Cles.NOM, e.getNom());
                    i.putExtra(Cles.SPECIALITE, e.getSpecialite());
                    i.putExtra(Cles.TARIF, e.getTarifHoraire());
                    i.putExtra(Cles.TEL, e.getTelephone());
                    i.putExtra(Cles.EMAIL, e.getEmail());
                    i.putExtra(Cles.LAT, e.getLatitude());
                    i.putExtra(Cles.LNG, e.getLongitude());
                    i.putExtra(Cles.DISPO, e.isEstDisponible());
                    i.putExtra(Cles.ICONE, e.getIconeResId());
                    i.putExtra(Cles.POSITION, position + 1);
                    i.putExtra(Cles.TOTAL, adapter.getCount());

                    startActivity(i);
                });
    }

    // Nfiltriw 3al nafs adapter
    private void appliquerFiltre() {
        adapter.filtrer(
                cbDispo.isChecked(),
                etRecherche.getText().toString());

        majCompteur();
    }

    // N7addthou nombre mta3 les experts
    private void majCompteur() {
        tvCompteur.setText(
                adapter.getCount() + " intervenant(s) trouvé(s)");
    }
}