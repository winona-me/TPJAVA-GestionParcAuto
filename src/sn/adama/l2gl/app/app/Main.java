package sn.adama.l2gl.app.app;

import sn.adama.l2gl.app.model.*;
import sn.adama.l2gl.app.service.ParcAutoService;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        /*
         * =====================================================
         * ÉTAPE 1 — Liste des 14 comportements
         * Parc automobile — Interfaces fonctionnelles & Lambdas
         * =====================================================
         *
         * A — TESTS (Predicate<T>) : répondent VRAI ou FAUX
         * ------------------------------------------------
         * 1. "Véhicule disponible ?"
         * → On vérifie si le statut du véhicule est "disponible".
         * Retourne true si oui, false sinon.
         *
         * 2. "Véhicule en panne ?"
         * → On vérifie si le statut du véhicule est "en panne".
         * Retourne true si oui, false sinon.
         *
         * 3. "Kilométrage > seuil ?"
         * → On compare le kilométrage actuel du véhicule à une valeur limite.
         * Retourne true si le kilométrage dépasse ce seuil.
         *
         * 4. "Véhicule à réviser ?"
         * → On vérifie si le kilométrage dépasse un seuil OU si l'année
         * du véhicule est trop ancienne (inférieure à une année limite).
         * Retourne true si l'une des deux conditions est vraie.
         *
         * 5. "Conducteur autorisé ?"
         * → On vérifie si le permis du conducteur correspond à un format donné
         * (ex: commence par la lettre 'B').
         * Retourne true si le permis est valide.
         *
         * B — TRANSFORMATIONS (Function<T,R>) : retournent une valeur
         * ------------------------------------------------------------
         * 6. "Résumé véhicule" → String
         * → On construit une phrase de description du véhicule
         * (marque, modèle, immatriculation, statut...).
         * Retourne cette phrase sous forme de texte.
         *
         * 7. "Extraire immatriculation" → String
         * → On récupère uniquement l'immatriculation du véhicule.
         * Retourne cette chaîne de caractères.
         *
         * 8. "Calculer âge du véhicule" → int
         * → On soustrait l'année de fabrication du véhicule
         * à l'année actuelle.
         * Retourne un entier représentant l'âge en années.
         *
         * 9. "Coût total d'un entretien" → int
         * → On additionne le coût de base de l'entretien
         * et une taxe fixe définie.
         * Retourne le montant total en entier.
         *
         * C — ACTIONS (Consumer<T>) : ne retournent rien
         * -----------------------------------------------
         * 10. "Marquer véhicule en révision"
         * → On change le statut du véhicule à "en révision".
         * Aucune valeur retournée, l'objet est modifié directement.
         *
         * 11. "Augmenter kilométrage d'un véhicule de X"
         * → On ajoute une valeur X au kilométrage actuel du véhicule.
         * Aucune valeur retournée, l'objet est modifié directement.
         *
         * 12. "Terminer une location (mettre dateFin)"
         * → On enregistre la date de fin d'une location.
         * Aucune valeur retournée, l'objet est modifié directement.
         *
         * D — COMPARAISONS (Comparator<T>) : ordre entre 2 éléments
         * ----------------------------------------------------------
         * 13. "Comparer deux véhicules par kilométrage (ordre croissant)"
         * → On soustrait le kilométrage du véhicule A à celui du véhicule B.
         * Retourne un nombre négatif, zéro, ou positif selon l'ordre.
         *
         * 14. "Comparer deux véhicules par immatriculation (ordre alphabétique)"
         * → On compare les immatriculations des deux véhicules comme des textes.
         * Retourne un nombre selon l'ordre alphabétique.
         *
         * =====================================================
         * MINI-CONCLUSION
         * =====================================================
         * Séparer les comportements en 4 catégories (test, transformation,
         * action, comparaison) permet de choisir directement la bonne
         * interface fonctionnelle Java (Predicate, Function, Consumer, Comparator).
         * Cela rend le code plus lisible, mieux organisé et plus facile
         * à maintenir ou faire évoluer.
         * =====================================================
         */

        /*
         * Mini-conclusion :
          Rep: Parce que chaque catégorie correspond directement à une interface
          fonctionnelle Java :
          
          Un test → Predicate (retourne boolean)
          Une transformation → Function (retourne une valeur)
          Une action → Consumer (ne retourne rien)
          Une comparaison → Comparator (compare deux objets)
         */



        // =====================================================
        // DONNÉES DE TEST — la flotte
        // =====================================================

        List<Vehicule> flotte = new ArrayList<>();
        flotte.add(new Vehicule("DK-1234-A", "Peugeot", "208",  2018, 95000, "disponible"));
        flotte.add(new Vehicule("DK-5678-B", "Renault", "Clio", 2015, 150000, "en panne"));
        flotte.add(new Vehicule("DK-9012-C", "Toyota",  "Yaris",2020, 40000, "disponible"));
        flotte.add(new Vehicule("DK-3456-D", "Hyundai", "i10",  2012, 200000, "en révision"));

        List<Conducteur> conducteurs = new ArrayList<>();
        conducteurs.add(new Conducteur("Awa Diallo",   "B45678"));
        conducteurs.add(new Conducteur("Moussa Ndiaye","A12345"));

        List<Entretien> entretiens = new ArrayList<>();
        entretiens.add(new Entretien("Vidange",          25000));
        entretiens.add(new Entretien("Changement pneus", 80000));

        Location location = new Location(flotte.get(0), conducteurs.get(0), "2025-01-10");

        ParcAutoService service = new ParcAutoService();

        // =====================================================
        // A — TESTS (Testable<T>) → retournent boolean
        // =====================================================

        // Comportement 1 — Véhicule disponible ?
        Testable<Vehicule> estDisponible = v -> v.getStatut().equals("disponible");
        System.out.println("=== Comportement 1 : Véhicules disponibles ===");
        List<Vehicule> dispos = service.filtrerVehicules(flotte, estDisponible);
        for (Vehicule v : dispos) System.out.println("  " + v);

        // Comportement 2 — Véhicule en panne ?
        Testable<Vehicule> estEnPanne = v -> v.getStatut().equals("en panne");
        System.out.println("\n=== Comportement 2 : Véhicules en panne ===");
        List<Vehicule> pannes = service.filtrerVehicules(flotte, estEnPanne);
        for (Vehicule v : pannes) System.out.println("  " + v);

        // Comportement 3 — Kilométrage > seuil ?
        int seuilKm = 100000;
        Testable<Vehicule> kmDepasse = v -> v.getKilometrage() > seuilKm;
        System.out.println("\n=== Comportement 3 : Kilométrage > " + seuilKm + " ===");
        List<Vehicule> hautKm = service.filtrerVehicules(flotte, kmDepasse);
        for (Vehicule v : hautKm) System.out.println("  " + v);

        // Comportement 4 — Véhicule à réviser ? (km > seuil OU année < seuilAnnée)
        int seuilAnnee = 2016;
        Testable<Vehicule> aReviser = v -> v.getKilometrage() > seuilKm
                                       || v.getAnnee() < seuilAnnee;
        System.out.println("\n=== Comportement 4 : Véhicules à réviser ===");
        List<Vehicule> aRev = service.filtrerVehicules(flotte, aReviser);
        for (Vehicule v : aRev) System.out.println("  " + v);

        // Comportement 5 — Conducteur autorisé ? (permis commence par 'B')
        Testable<Conducteur> permisValide = c -> c.getPermis().startsWith("B");
        System.out.println("\n=== Comportement 5 : Conducteurs autorisés (permis B) ===");
        for (Conducteur c : conducteurs) {
            System.out.println("  " + c.getNom() + " → autorisé : "
                               + permisValide.tester(c));
        }

        // =====================================================
        // B — TRANSFORMATIONS (Transformable<T,R>) → retournent une valeur
        // =====================================================

        // Comportement 6 — Résumé véhicule (String)
        Transformable<Vehicule, String> resume =
            v -> v.getMarque() + " " + v.getModele()
               + " (" + v.getAnnee() + ") - " + v.getStatut();
        System.out.println("\n=== Comportement 6 : Résumés véhicules ===");
        List<String> resumes = service.mapperVehicules(flotte, resume);
        for (String r : resumes) System.out.println("  " + r);

        // Comportement 7 — Extraire immatriculation (String)
        Transformable<Vehicule, String> extraireImmat = v -> v.getImmatriculation();
        System.out.println("\n=== Comportement 7 : Immatriculations ===");
        List<String> immats = service.mapperVehicules(flotte, extraireImmat);
        for (String i : immats) System.out.println("  " + i);

        // Comportement 8 — Calculer âge du véhicule (int)
        int anneeActuelle = 2026;
        Transformable<Vehicule, Integer> age = v -> anneeActuelle - v.getAnnee();
        System.out.println("\n=== Comportement 8 : Âge des véhicules ===");
        for (Vehicule v : flotte) {
            System.out.println("  " + v.getImmatriculation()
                               + " → " + age.transformer(v) + " ans");
        }

        // Comportement 9 — Coût total d'un entretien (coût + taxe fixe)
        int taxeFixe = 5000;
        Transformable<Entretien, Integer> coutTotal = e -> e.getCout() + taxeFixe;
        System.out.println("\n=== Comportement 9 : Coût total entretiens ===");
        for (Entretien e : entretiens) {
            System.out.println("  " + e.getDescription()
                               + " → " + coutTotal.transformer(e) + " FCFA");
        }

        // =====================================================
        // C — ACTIONS (Actionnable<T>) → void
        // =====================================================

        // Comportement 10 — Marquer véhicule en révision
        Actionnable<Vehicule> marquerRevision = v -> v.setStatut("en révision");
        System.out.println("\n=== Comportement 10 : Marquer tous en révision ===");
        service.appliquerSurVehicules(flotte, marquerRevision);
        for (Vehicule v : flotte) System.out.println("  " + v);

        // Comportement 11 — Augmenter kilométrage de X
        int ajoutKm = 500;
        Actionnable<Vehicule> augmenterKm =
            v -> v.setKilometrage(v.getKilometrage() + ajoutKm);
        System.out.println("\n=== Comportement 11 : Augmenter km de " + ajoutKm + " ===");
        service.appliquerSurVehicules(flotte, augmenterKm);
        for (Vehicule v : flotte) System.out.println("  " + v);

        // Comportement 12 — Terminer une location (mettre dateFin)
        Actionnable<Location> terminerLocation = l -> l.setDateFin("2025-01-20");
        System.out.println("\n=== Comportement 12 : Terminer la location ===");
        terminerLocation.agir(location);
        System.out.println("  " + location);

        // =====================================================
        // D — COMPARAISONS (Comparateur<T>) → int
        // =====================================================

        // Comportement 13 — Trier par kilométrage croissant
        Comparateur<Vehicule> parKm = (a, b) -> a.getKilometrage() - b.getKilometrage();
        System.out.println("\n=== Comportement 13 : Tri par kilométrage ===");
        service.trierVehicules(flotte, parKm);
        for (Vehicule v : flotte) System.out.println("  " + v);

        // Comportement 14 — Trier par immatriculation alphabétique
        Comparateur<Vehicule> parImmat =
            (a, b) -> a.getImmatriculation().compareTo(b.getImmatriculation());
        System.out.println("\n=== Comportement 14 : Tri par immatriculation ===");
        service.trierVehicules(flotte, parImmat);
        for (Vehicule v : flotte) System.out.println("  " + v);

        System.out.println("\n✅ Les 14 comportements ont été exécutés avec succès !");
    
    }

}
