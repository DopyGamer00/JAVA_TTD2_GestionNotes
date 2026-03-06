package sn.sarrbaba.L2gl.app.model;

import java.util.Objects;

/**
 * QUESTION 1: Enseignant herite de Personne
 */
public class Enseignant extends Personne implements Affichable {
    private final String numeroSomme;
    
    /**
     * Constructeur avec validation
     */
    public Enseignant(String numeroSomme, String nom, String email) {
        super(nom, email);
        
        if (numeroSomme == null || numeroSomme.trim().isEmpty()) {
            throw new IllegalArgumentException("Le numéro SOMNE ne peut pas être vide");
        }
        
        this.numeroSomme = numeroSomme;
    }
    
    public String getNumeroSomme() {
        return numeroSomme;
    }
    
    /**
     * QUESTION 1: implentation de la methode abstraite role()
     * Utilisation de getClass().getName()
     */
    @Override
    public String role() {
        return this.getClass().getName();
    }
    
    /**
     * QUESTION 3: Implementation de l'interface Affichable
     */
    @Override
    public String afficher() {
        return "Enseignant: " + getNom() + " (" + numeroSomme + ")";
    }
    
    /**
     * Redefinition de identite() pour Enseignant
     */
    @Override
    public String identite() {
        return super.identite() + " - N°: " + numeroSomme;
    }
    
    @Override
    public String toString() {
        return "Enseignant{nom=" + getNom() + ", numero=" + numeroSomme + "}";
    }
}