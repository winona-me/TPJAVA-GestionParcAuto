package sn.adama.l2gl.app.model;

@FunctionalInterface
public interface Actionnable<T> {
    /**
     * Effectue une action sur un objet de type T.
     * Ne retourne rien (void).
     * @param t l'objet sur lequel agir
     */
    void agir(T t);
}