package sn.sarrbaba.L2gl.app.model;

/**
 * QUESTION 10: Registre generique pour objets Identifiable
 * Stocke des elements sans doublons d'identite
 */
public class Registre<T extends Identifiable> {
    private final T[] elements;
    private int taille;
    
  
    @SuppressWarnings("unchecked")
    public Registre(int capacite) {
        if (capacite <= 0) {
            throw new IllegalArgumentException("La capacité doit être positive");
        }
        // creer tableau generique
        this.elements = (T[]) new Identifiable[capacite];
        this.taille = 0;
    }
    

    public void ajouter(T e) {
        if (e == null) {
            throw new IllegalArgumentException("Élément null interdit");
        }
        
        // on verifier si lidentifiant existe dejaa
        if (chercherParId(e.identifiant()) != null) {
            throw new IllegalArgumentException("Doublon d'identité: " + e.identifiant());
        }
        
        if (taille >= elements.length) {
            throw new IllegalStateException("Registre plein");
        }
        
        elements[taille] = e;
        taille++;
    }
    
   
    public T chercherParId(String id) {
        if (id == null) return null;
        
        for (int i = 0; i < taille; i++) {
            if (id.equals(elements[i].identifiant())) {
                return elements[i];
            }
        }
        return null;
    }
    
    public int taille() {
        return taille;
    }
    
    public boolean estPlein() {
        return taille >= elements.length;
    }
    
    /**
     * recuperer ici les element(pour test)
     */
    public T[] getElements() {
        return elements;
    }
}