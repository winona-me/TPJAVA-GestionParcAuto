package sn.adama.l2gl.app.model;

@FunctionalInterface
public interface Testable<T> {
    /**
     * Teste une condition sur un objet de type T.
     * @param t l'objet à tester
     * @return true si la condition est vérifiée, false sinon
     */
    boolean tester(T t);
}