package sn.adama.l2gl.app.model;

public class Vehicule {

    private String immatriculation;
    private String marque;
    private String modele;
    private int annee;
    private int kilometrage;
    private String statut; // "disponible", "en panne", "en révision"

    // Constructeur
    public Vehicule(String immatriculation, String marque,
                    String modele, int annee,
                    int kilometrage, String statut) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.kilometrage = kilometrage;
        this.statut = statut;
    }

    // Getters
    public String getImmatriculation() { return immatriculation; }
    public String getMarque()          { return marque; }
    public String getModele()          { return modele; }
    public int getAnnee()              { return annee; }
    public int getKilometrage()        { return kilometrage; }
    public String getStatut()          { return statut; }

    // Setters
    public void setStatut(String statut)         { this.statut = statut; }
    public void setKilometrage(int kilometrage)   { this.kilometrage = kilometrage; }

    @Override
    public String toString() {
        return marque + " " + modele + " [" + immatriculation + "] "
               + kilometrage + "km - " + statut;
    }
}