package sn.sarrbaba.L2gl.app.model;

import java.util.Objects;

/**
 * QUESTION 1: Etudiant hérite de Personne
 * QUESTION 5: Commentaire identité - identité = matricule uniquement
 */
public final class Etudiant extends Personne implements Affichable, Identifiable {
    private final String matricule;  // Identité métier
    
    /**
     * Constructeur avec validation
     */
    public Etudiant(String matricule, String nom, String email) {
        super(nom, email);  // Appelle le constructeur de Personne
        
        // Validation matricule (format YYYY-NNN ou au moins non vide)
        if (matricule == null || matricule.trim().isEmpty()) {
            throw new IllegalArgumentException("Le matricule ne peut pas être vide");
        }
        // Option: validation format YYYY-NNN
        if (!matricule.matches("\\d{4}-\\d{3}")) {
            throw new IllegalArgumentException("Format matricule: YYYY-NNN (ex: 2026-001)");
        }
        
        this.matricule = matricule;
    }
    
    public String getMatricule() {
        return matricule;
    }
    
    /**
     * QUESTION 1: Implémentation de la méthode abstraite role()
     */
    @Override
    public String role() {
        return "Étudiant";
    }
    
    /**
     * QUESTION 2: Redéfinition de identite() pour inclure le matricule
     */
    @Override
    public String identite() {
        return super.identite() + " - Matricule: " + matricule;
    }
    
    /**
     * QUESTION 2: Surcharge volontairement piégeuse (même nom, paramètre en plus)
     */
    public String identite(String prefixe) {
        return prefixe + " - " + identite();
    }
    
    /**
     * QUESTION 3: Implémentation de l'interface Affichable
     */
    @Override
    public String afficher() {
        return "Étudiant: " + matricule + " - " + getNom();
    }
    
    /**
     * QUESTION 10: Implémentation de l'interface Identifiable
     */
    @Override
    public String identifiant() {
        return matricule;
    }
    
    /**
     * QUESTION 6: equals et hashCode basés uniquement sur matricule
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Etudiant etudiant = (Etudiant) obj;
        return Objects.equals(matricule, etudiant.matricule);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(matricule);
    }
    
    @Override
    public String toString() {
        return "Etudiant{matricule=" + matricule + ", nom=" + getNom() + "}";
    }
}