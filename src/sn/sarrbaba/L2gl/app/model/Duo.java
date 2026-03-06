package sn.sarrbaba.L2gl.app.model;

import java.util.Objects;

/**
 * QUESTION 8: Classe générique Duo<A, B>
 * Contient deux valeurs de types différents
 */
public final class Duo<A, B> {
    private final A a;
    private final B b;
    
    /**
     * Constructeur avec validation (interdit null)
     */
    public Duo(A a, B b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Les éléments ne peuvent pas être null");
        }
        this.a = a;
        this.b = b;
    }
    
    public A getA() {
        return a;
    }
    
    public B getB() {
        return b;
    }
    
    @Override
    public String toString() {
        return "Duo{" + a + ", " + b + "}";
    }
    
    /**
     * equals base sur les deux elements
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Duo<?, ?> duo = (Duo<?, ?>) obj;
        return Objects.equals(a, duo.a) && Objects.equals(b, duo.b);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(a, b);
    }
}