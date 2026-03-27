package sn.adama.l2gl.app.model;

public class Conducteur {

    private String nom;
    private String permis; // ex: "B12345", "A9876"

    public Conducteur(String nom, String permis) {
        this.nom = nom;
        this.permis = permis;
    }

    public String getNom()    { return nom; }
    public String getPermis() { return permis; }

    @Override
    public String toString() {
        return nom + " (permis: " + permis + ")";
    }
}