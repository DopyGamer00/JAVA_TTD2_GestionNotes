package sn.sarrbaba.L2gl.app.model;

/**
 * QUESTION 10: Registre générique pour objets Identifiable
 * Stocke des éléments sans doublons d'identité
 */
public class Registre<T extends Identifiable> {
    private final T[] elements;
    private int taille;
    
    /**
     * Constructeur avec taille fixe
     * @param capacite Taille maximale du registre
     */
    @SuppressWarnings("unchecked")
    public Registre(int capacite) {
        if (capacite <= 0) {
            throw new IllegalArgumentException("La capacité doit être positive");
        }
        // Création d'un tableau générique - cast nécessaire en Java
        this.elements = (T[]) new Identifiable[capacite];
        this.taille = 0;
    }
    
    /**
     * Ajoute un élément s'il n'y a pas de doublon d'identité
     * @param e L'élément à ajouter
     * @throws IllegalArgumentException si e est null ou si identifiant déjà présent
     */
    public void ajouter(T e) {
        if (e == null) {
            throw new IllegalArgumentException("Élément null interdit");
        }
        
        // Vérifier si l'identifiant existe déjà
        if (chercherParId(e.identifiant()) != null) {
            throw new IllegalArgumentException("Doublon d'identité: " + e.identifiant());
        }
        
        if (taille >= elements.length) {
            throw new IllegalStateException("Registre plein");
        }
        
        elements[taille] = e;
        taille++;
    }
    
    /**
     * Recherche un élément par son identifiant
     * @param id L'identifiant recherché
     * @return L'élément trouvé ou null
     */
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
     * Récupère tous les éléments (pour test)
     */
    public T[] getElements() {
        return elements;
    }
}