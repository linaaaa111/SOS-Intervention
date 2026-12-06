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

                    Intent i = new Intent(
                            MainActivity.this, DetailActivity.class);

                    i.putExtra("WYL_EXPERT_NOM", e.getNom());
                    i.putExtra("WYL_EXPERT_SPECIALITE", e.getSpecialite());
                    i.putExtra("WYL_EXPERT_TARIF", e.getTarifHoraire());
                    i.putExtra("WYL_EXPERT_TEL", e.getTelephone());
                    i.putExtra("WYL_EXPERT_EMAIL", e.getEmail());
                    i.putExtra("WYL_EXPERT_LAT", e.getLatitude());
                    i.putExtra("WYL_EXPERT_LNG", e.getLongitude());
                    i.putExtra("WYL_EXPERT_DISPO", e.isEstDisponible());
                    i.putExtra("WYL_EXPERT_ICONE", e.getIconeResId());
                    i.putExtra("WYL_EXPERT_POSITION", position + 1);
                    i.putExtra("WYL_EXPERT_TOTAL", adapter.getCount());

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