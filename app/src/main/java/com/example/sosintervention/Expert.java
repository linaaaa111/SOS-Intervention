package com.example.sosintervention;

// lclass hethy tepresenti l'expert
public class Expert {
    // les informations mta3 l'expert
    private String nom, specialite, telephone, email;
    // tarif bel se3a w coordonnées GPS
    private double tarifHoraire, latitude, longitude;
    // edhiya tkolna kien l'expert disponible wala le
    private boolean estDisponible;
    private int iconeResId; // el id mta3 el icône fi drawable

    // constructeur : ya3ti valeurs lel les attributs el koll
    public Expert(String nom, String specialite, double tarifHoraire, String telephone,
                  String email, double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // getters : bech na9raw les valeurs men barra lclasse
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }
}