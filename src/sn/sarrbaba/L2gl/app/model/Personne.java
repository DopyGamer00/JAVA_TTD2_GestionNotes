package sn.sarrbaba.L2gl.app.model;

/**
 * QUESTION 1: Personne abstraite + heritage
 * Classe abstraite qui sert de base pour Etudiant et Enseignant
 */
public abstract class Personne {
    // Attributs private et final 
    private final String nom;
    private final String email;
    
    /**
     * Constructeur avec validations 
     */
    public Personne(String nom, String email) {
        // Validation nom
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        
        // Validation email
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("L'email ne peut pas être vide");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("L'email doit contenir @");
        }
        
        this.nom = nom;
        this.email = email;
    }
    
    // Getters uniquement (pas de setters)
    public String getNom() {
        return nom;
    }
    
    public String getEmail() {
        return email;
    }
    
    /**
     * Méthode abstraite - chaque sous-classe doit definir son role weshhhh
     */
    public abstract String role();
    
    /**
     * QUESTION 2: Methode identite() pour la surcharge/redéfinition weshhh
     */
    public String identite() {
        return nom + " (" + email + ")";
    }
    
    /**
     * QUESTION 11: Methode final carte() - op redefinir ici 
     * Format officiel impose a toutes les sous-classes
     */
    public final String carte() {
        return "ROLE: " + role() + "\n" +
               "IDENTITE: " + identite() + "\n" +
               "CONTACT: " + email;
    }
}