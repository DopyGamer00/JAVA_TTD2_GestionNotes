package sn.sarrbaba.L2gl.app.model;

import java.util.Objects;  // ← AJOUTE CETTE LIGNE !

public class Matiere implements Affichable, Identifiable {
    private final String code;
    private final String libelle;
    private final double coefficient;
    
    public Matiere(String code, String libelle, double coefficient) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Le code ne peut pas être vide");
        }
        if (libelle == null || libelle.trim().isEmpty()) {
            throw new IllegalArgumentException("Le libellé ne peut pas être vide");
        }
        if (coefficient <= 0) {
            throw new IllegalArgumentException("Le coefficient doit être > 0");
        }
        this.code = code;
        this.libelle = libelle;
        this.coefficient = coefficient;
    }
    
    public Matiere(String code, String libelle) {
        this(code, libelle, 1.0);
    }
    
    public String getCode() { return code; }
    public String getLibelle() { return libelle; }
    public double getCoefficient() { return coefficient; }
    
    @Override
    public String afficher() {
        return "Matière: " + code + " - " + libelle + " (coef: " + coefficient + ")";
    }
    
    @Override
    public String identifiant() {
        return code;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Matiere matiere = (Matiere) obj;
        return Objects.equals(code, matiere.code);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
    
    @Override
    public String toString() {
        return "Matière{code=" + code + ", libelle=" + libelle + ", coefficient=" + coefficient + "}";
    }
}