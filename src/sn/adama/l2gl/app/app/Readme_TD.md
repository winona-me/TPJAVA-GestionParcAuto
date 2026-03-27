
 * =====================================================
 * ÉTAPE 2 — Regroupement des 14 comportements par forme
 * =====================================================
 *
 * # | Comportement                              | Groupe | Signature pressentie
 * --|-------------------------------------------|--------|---------------------------------------------
 * 1 | Véhicule disponible ?                     |   A    | Predicate<Vehicule>      → boolean test(Vehicule v)
 * 2 | Véhicule en panne ?                       |   A    | Predicate<Vehicule>      → boolean test(Vehicule v)
 * 3 | Kilométrage > seuil ?                     |   A    | Predicate<Vehicule>      → boolean test(Vehicule v)
 * 4 | Véhicule à réviser ? (km OU année)        |   A    | Predicate<Vehicule>      → boolean test(Vehicule v)
 * 5 | Conducteur autorisé ? (format permis)     |   A    | Predicate<Conducteur>    → boolean test(Conducteur c)
 * --|-------------------------------------------|--------|---------------------------------------------
 * 6 | Résumé véhicule                           |   B    | Function<Vehicule,String>→ String apply(Vehicule v)
 * 7 | Extraire immatriculation                  |   B    | Function<Vehicule,String>→ String apply(Vehicule v)
 * 8 | Calculer âge du véhicule                  |   B    | Function<Vehicule,Integer>→ Integer apply(Vehicule v)
 * 9 | Coût total d'un entretien                 |   B    | Function<Entretien,Integer>→ Integer apply(Entretien e)
 * --|-------------------------------------------|--------|---------------------------------------------
 *10 | Marquer véhicule en révision              |   C    | Consumer<Vehicule>       → void accept(Vehicule v)
 *11 | Augmenter kilométrage de X                |   C    | Consumer<Vehicule>       → void accept(Vehicule v)
 *12 | Terminer une location (mettre dateFin)    |   C    | Consumer<Location>       → void accept(Location l)
 * --|-------------------------------------------|--------|---------------------------------------------
 *13 | Comparer par kilométrage (croissant)      |   D    | Comparator<Vehicule>     → int compare(Vehicule a, Vehicule b)
 *14 | Comparer par immatriculation (alphabétique)|  D    | Comparator<Vehicule>     → int compare(Vehicule a, Vehicule b)
 *
 * =====================================================
 * LÉGENDE DES GROUPES
 * =====================================================
 * Groupe A → Predicate<T>     : prend 1 objet, retourne boolean
 * Groupe B → Function<T,R>    : prend 1 objet, retourne une valeur R
 * Groupe C → Consumer<T>      : prend 1 objet, ne retourne rien
 * Groupe D → Comparator<T>    : prend 2 objets, retourne un int
 * =====================================================
 
Rep 2 : Parce qu'en Java, ce qui différencie les interfaces fonctionnelles, c'est uniquement la forme (la signature), pas le contenu.
Peu importe ce que fait le comportement à l'intérieur, si deux comportements reçoivent le même type d'entrée et retournent le même type de sortie, ils ont la même signature → donc la même interface fonctionnelle peut les représenter tous les deux.

Rep 3 :
@FunctionalInterface garantit au compilateur trois choses :

- Une seule méthode abstraite → si on en ajoute une deuxième par erreur, le compilateur refuse de compiler.
- Compatibilité avec les lambdas → Java sait qu'on pourra écrire t -> ... pour implémenter cette interface en une ligne.
- Un contrat clair et stable → toute personne qui utilise cette interface sait exactement ce qu'elle reçoit et ce qu'elle retourne.
 
 Rep 4 : 
 Parce que la boucle est écrite une seule fois dans la méthode, et le comportement est passé en paramètre.

Tu veux filtrer les disponibles ? → tu passes v -> v.isDisponible()
Tu veux filtrer les en panne ? → tu passes v -> v.isEnPanne()
La boucle for, elle, ne change jamais.