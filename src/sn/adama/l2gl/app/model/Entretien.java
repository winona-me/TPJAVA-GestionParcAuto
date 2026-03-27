package sn.adama.l2gl.app.model;

public class Entretien {

    private String description;
    private int cout; // coût de base en FCFA

    public Entretien(String description, int cout) {
        this.description = description;
        this.cout = cout;
    }

    public String getDescription() { return description; }
    public int getCout()           { return cout; }

    @Override
    public String toString() {
        return description + " → " + cout + " FCFA";
    }
}