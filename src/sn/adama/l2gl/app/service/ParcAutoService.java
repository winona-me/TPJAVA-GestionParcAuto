package sn.adama.l2gl.app.service;

import java.util.ArrayList;
import java.util.List;
import sn.adama.l2gl.app.model.Actionnable;
import sn.adama.l2gl.app.model.Comparateur;
import sn.adama.l2gl.app.model.Testable;
import sn.adama.l2gl.app.model.Transformable;
import sn.adama.l2gl.app.model.Vehicule;

public class ParcAutoService {

    /**
     * MÉTHODE 1 — Filtrer
     * Parcourt la liste src et garde uniquement les véhicules
     * pour lesquels la règle retourne true.
     *
     * @param src   la liste de véhicules à filtrer
     * @param regle le comportement de test (Testable)
     * @return une nouvelle liste contenant les véhicules filtrés
     */
    public List<Vehicule> filtrerVehicules(List<Vehicule> src, Testable<Vehicule> regle) {
        List<Vehicule> resultat = new ArrayList<>();
        for (Vehicule v : src) {
            if (regle.tester(v)) {   // on demande à la règle si ce véhicule passe le test
                resultat.add(v);
            }
        }
        return resultat;
    }

    /**
     * MÉTHODE 2 — Mapper (transformer)
     * Parcourt la liste src et transforme chaque véhicule
     * en une valeur String grâce à la fonction f.
     *
     * @param src la liste de véhicules à transformer
     * @param f   le comportement de transformation (Transformable)
     * @return une nouvelle liste de String (résultats des transformations)
     */
    public List<String> mapperVehicules(List<Vehicule> src, Transformable<Vehicule, String> f) {
        List<String> resultat = new ArrayList<>();
        for (Vehicule v : src) {
            resultat.add(f.transformer(v));  // on transforme chaque véhicule en String
        }
        return resultat;
    }

    /**
     * MÉTHODE 3 — Appliquer une action
     * Parcourt la liste src et applique l'action sur chaque véhicule.
     * Ne retourne rien (void) car on modifie les objets directement.
     *
     * @param src    la liste de véhicules
     * @param action le comportement d'action (Actionnable)
     */
    public void appliquerSurVehicules(List<Vehicule> src, Actionnable<Vehicule> action) {
        for (Vehicule v : src) {
            action.agir(v);   // on applique l'action sur chaque véhicule
        }
    }

    /**
     * MÉTHODE 4 — Trier
     * Trie la liste src en place selon l'ordre défini par cmp.
     * Utilise le tri à bulles (bubble sort) avec for classique.
     *
     * @param src la liste de véhicules à trier
     * @param cmp le comportement de comparaison (Comparateur)
     */
    public void trierVehicules(List<Vehicule> src, Comparateur<Vehicule> cmp) {
        int n = src.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                Vehicule a = src.get(j);
                Vehicule b = src.get(j + 1);
                if (cmp.comparer(a, b) > 0) {  // si a doit venir APRÈS b → on échange
                    src.set(j, b);
                    src.set(j + 1, a);
                }
            }
        }
    }
}