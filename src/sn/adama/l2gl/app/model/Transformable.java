package sn.adama.l2gl.app.model;

@FunctionalInterface
public interface Transformable<T, R> {
    /**
     * Transforme un objet de type T en une valeur de type R.
     * @param t l'objet à transformer
     * @return la valeur transformée de type R
     */
    R transformer(T t);
}