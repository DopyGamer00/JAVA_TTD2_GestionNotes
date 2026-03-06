package sn.sarrbaba.L2gl.app.model;

import java.util.Objects;

/**
 * QUESTION 1: Etudiant herite de Personne
 * QUESTION 5: Commentaire identite - identite = matricule uniquement
 */
public final class Etudiant extends Personne implements Affichable, Identifiable {
    private final String matricule;  // Identite metier
    
    /**
     * Constructeur avec validation
     */
    public Etudiant(String matricule, String nom, String email) {
        super(nom, email);  // Appelle le constructeur de Personne
        
        // Validation matricule (format YYYY-NNN ou au moins non vide)
        if (matricule == null || matricule.trim().isEmpty()) {
            throw new IllegalArgumentException("Le matricule ne peut pas être vide");
        }
        // ici validation format YYYY-NNN
        if (!matricule.matches("\\d{4}-\\d{3}")) {
            throw new IllegalArgumentException("Format matricule: YYYY-NNN (ex: 2026-001)");
        }
        
        this.matricule = matricule;
    }
    
    public String getMatricule() {
        return matricule;
    }
    
    /**
     * QUESTION 1: Implementation de la methode abstraite role()
     */
    @Override
    public String role() {
        return "Étudiant";
    }
    
    /**
     * QUESTION 2: Redefinition de identite() pour inclure le matricule
     */
    @Override
    public String identite() {
        return super.identite() + " - Matricule: " + matricule;
    }
    
    /**
     * QUESTION 2: Surcharge 
     */
    public String identite(String prefixe) {
        return prefixe + " - " + identite();
    }
    
    /**
     * QUESTION 3: Implementation de l'interface affichable
     */
    @Override
    public String afficher() {
        return "Étudiant: " + matricule + " - " + getNom();
    }
    
    /**
     * QUESTION 10: Implementation de l'interface Identifiable
     */
    @Override
    public String identifiant() {
        return matricule;
    }
    
    /**
     * QUESTION 6: equals et hashCode bases seulement sur matricule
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