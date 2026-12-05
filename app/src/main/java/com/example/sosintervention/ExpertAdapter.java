package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Locale;

// el adapter yorbot el liste mta3 el experts bel ListView
public class ExpertAdapter extends ArrayAdapter<Expert> {
    // blasa mou2a9ta mta3 el user (Tunis), mba3d nbadlouh l Cles
    private static final double USER_LAT = 36.8065;
    private static final double USER_LNG = 10.1815;

    private final ArrayList<Expert> tous; // el liste el kemla

    public ExpertAdapter(@NonNull Context ctx, @NonNull ArrayList<Expert> data) {
        super(ctx, 0, new ArrayList<>(data));
        this.tous = new ArrayList<>(data);
    }

    // nfiltriw 3la nafs el adapter, mnghyr ma nasn3ou wehed jdid
    public void filtrer(boolean seulementDispo, String recherche) {
        String q = recherche == null ? "" : recherche.trim().toLowerCase(Locale.ROOT);
        clear();
        for (Expert e : tous) {
            boolean okDispo = !seulementDispo || e.isEstDisponible();
            boolean okTexte = q.isEmpty()
                    || e.getNom().toLowerCase(Locale.ROOT).contains(q)
                    || e.getSpecialite().toLowerCase(Locale.ROOT).contains(q);
            if (okDispo && okTexte) add(e);
        }
        notifyDataSetChanged();
    }

    // n7esbou el distance bel km (formule mta3 Haversine)
    static double distanceKm(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return 6371 * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // nasn3ou ligne jdid ken ma famech wehed 9dim
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }
        ImageView icone = convertView.findViewById(R.id.imgIcone);
        TextView nom = convertView.findViewById(R.id.tvNom);
        TextView specialite = convertView.findViewById(R.id.tvSpecialite);
        TextView distance = convertView.findViewById(R.id.tvDistance);
        TextView tarif = convertView.findViewById(R.id.tvTarif);
        View pastille = convertView.findViewById(R.id.viewDispo);

        // n3abbiw el ligne b les données taa  el expert
        Expert e = getItem(position);
        icone.setImageResource(e.getIconeResId());
        nom.setText(e.getNom());
        specialite.setText(e.getSpecialite());
        tarif.setText(String.format(Locale.FRANCE, "%.0f DT/h", e.getTarifHoraire()));
        distance.setText(String.format(Locale.FRANCE, "à %.1f km",
                distanceKm(USER_LAT, USER_LNG, e.getLatitude(), e.getLongitude())));
        pastille.setBackgroundResource(
                e.isEstDisponible() ? R.drawable.dot_green : R.drawable.dot_red);

        // mouch dispo w tarif akther > 50 : fond gris w tarif a7mer mchattab
        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.LTGRAY);
            tarif.setTextColor(Color.RED);
            tarif.setPaintFlags(tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // nraj3ou el style el 3adi 5ater el ListView t3awed testa3mel el ostra
            convertView.setBackgroundColor(Color.TRANSPARENT);
            tarif.setTextColor(Color.DKGRAY);
            tarif.setPaintFlags(tarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }
        return convertView;
    }
}