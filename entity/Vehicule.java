package entity;

public class Vehicule {
    private static int compteur = 0;
    private int id;
    private String marque;
    private String modele;
    private int kilometrage;
    private double tarifJournalier;

    public Vehicule(String marque, String modele, int kilometrage, double tarifJournalier) {
        this.id = ++compteur;
        this.marque = marque;
        this.modele = modele;
        this.kilometrage = kilometrage;
        this.tarifJournalier = tarifJournalier;
    }

    public int getId() { return id; }
    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public int getKilometrage() { return kilometrage; }
    public double getTarifJournalier() { return tarifJournalier; }

    @Override
    public String toString() {
        return "ID: " + id + " Marque: " + marque + " Modèle: " + modele + "  Km: " + kilometrage + " Tarif: " + tarifJournalier + " €/jour";
    }
}