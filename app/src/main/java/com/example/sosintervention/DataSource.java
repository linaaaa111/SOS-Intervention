package com.example.sosintervention;
import java.util.ArrayList;
// houni 3ana 12 experts : fihom 6 disponibles w 6 le w fihom 4 mch dispo b tarif >50dt
public class DataSource {
    public static ArrayList<Expert> getExperts() {
        ArrayList<Expert> l = new ArrayList<>();
        l.add(new Expert("Ahmed Ben Salah", "Plombier", 40, "+21620111222", "ahmed.plomb@mail.tn", 36.8190, 10.1658, true, R.drawable.ic_build));
        l.add(new Expert("Karim Trabelsi", "Plombier", 65, "+21620333444", "karim.t@mail.tn", 36.8500, 10.2000, false, R.drawable.ic_build));
        l.add(new Expert("Slim Gharbi", "Serrurier", 55, "+21622555666", "slim.serrure@mail.tn", 36.7950, 10.1700, false, R.drawable.ic_lock));
        l.add(new Expert("Mourad Jlassi", "Serrurier", 35, "+21622777888", "mourad.j@mail.tn", 36.8300, 10.1500, true, R.drawable.ic_lock));
        l.add(new Expert("Hichem Dridi", "Réparateur machine à café", 45, "+21623999000", "hichem.cafe@mail.tn", 36.8000, 10.1900, true, R.drawable.ic_coffee));
        l.add(new Expert("Nabil Mansouri", "Réparateur machine à café", 60, "+21623121212", "nabil.m@mail.tn", 36.7800, 10.2200, false, R.drawable.ic_coffee));
        l.add(new Expert("Walid Chaabane", "Réparateur Telecom", 50, "+21624343434", "walid.telecom@mail.tn", 36.8400, 10.1300, true, R.drawable.ic_wifi));
        l.add(new Expert("Fares Hamdi", "Réparateur Telecom", 70, "+21624565656", "fares.h@mail.tn", 36.8700, 10.3000, false, R.drawable.ic_wifi));
        l.add(new Expert("Sami Ayari", "Électricien", 48, "+21625787878", "sami.elec@mail.tn", 36.8100, 10.0900, true, R.drawable.ic_bolt));
        l.add(new Expert("Anis Ferchichi", "Électricien", 80, "+21625909090", "anis.f@mail.tn", 36.7600, 10.2500, false, R.drawable.ic_bolt));
        l.add(new Expert("Bilel Zouari", "Chauffagiste", 52, "+21626010101", "bilel.chauffage@mail.tn", 36.8250, 10.2100, true, R.drawable.ic_flame));
        l.add(new Expert("Raouf Sassi", "Chauffagiste", 30, "+21626202020", "raouf.s@mail.tn", 36.7700, 10.1100, false, R.drawable.ic_flame));
        return l;
    }
}