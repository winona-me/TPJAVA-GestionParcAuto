package sn.adama.l2gl.app.model;

@FunctionalInterface
public interface Comparateur<T> {
    /**
     * Compare deux objets de même type T.
     * @param a le premier objet
     * @param b le deuxième objet
     * @return un entier négatif, zéro, ou positif
     *         selon que a est avant, égal, ou après b
     */
    int comparer(T a, T b);
}