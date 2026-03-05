package sn.sarrbaba.L2gl.app.model;

/**
 * QUESTION 1: Personne abstraite + héritage
 * Classe abstraite qui sert de base pour Etudiant et Enseignant
 */
public abstract class Personne {
    // Attributs private et final (ne peuvent pas changer après construction)
    private final String nom;
    private final String email;
    
    /**
     * Constructeur avec validations (non null/non vide + email contient @)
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
     * Méthode abstraite - chaque sous-classe doit définir son rôle
     */
    public abstract String role();
    
    /**
     * QUESTION 2: Méthode identite() pour la surcharge/redéfinition
     */
    public String identite() {
        return nom + " (" + email + ")";
    }
    
    /**
     * QUESTION 11: Méthode final carte() - ne peut pas être redéfinie
     * Format officiel imposé à toutes les sous-classes
     */
    public final String carte() {
        return "ROLE: " + role() + "\n" +
               "IDENTITE: " + identite() + "\n" +
               "CONTACT: " + email;
    }
}