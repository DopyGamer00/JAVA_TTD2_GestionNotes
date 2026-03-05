package sn.sarrbaba.L2gl.app.model;

import java.util.Objects;  // ← IMPORTANT !

public class Note {
    private final Etudiant etudiant;
    private final Matiere matiere;  // ← Module → Matiere
    private double valeur;
    
    public Note(Etudiant etudiant, Matiere matiere, double valeur) {  // ← Module → Matiere
        if (etudiant == null) {
            throw new IllegalArgumentException("L'étudiant ne peut pas être null");
        }
        if (matiere == null) {  // ← Module → Matiere
            throw new IllegalArgumentException("La matière ne peut pas être null");
        }
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit être entre 0 et 20");
        }
        
        this.etudiant = etudiant;
        this.matiere = matiere;  // ← Module → Matiere
        this.valeur = valeur;
    }
    
    public Etudiant getEtudiant() {
        return etudiant;
    }
    
    public Matiere getMatiere() {  // ← getModule → getMatiere
        return matiere;
    }
    
    public double getValeur() {
        return valeur;
    }
    
    public void setValeur(double valeur) {
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit être entre 0 et 20");
        }
        this.valeur = valeur;
    }
    
    public boolean estValidee() {
        return valeur >= 10;
    }
    
    public String mention() {
        if (valeur < 10) return "Ajourné";
        if (valeur < 12) return "Passable";
        if (valeur < 14) return "Assez bien";
        if (valeur < 16) return "Bien";
        return "Très bien";
    }
    
    public double points() {
        return valeur * matiere.getCoefficient();  // ← matiere au lieu de module
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Note note = (Note) obj;
        return Objects.equals(etudiant.getMatricule(), note.etudiant.getMatricule()) &&
               Objects.equals(matiere.getCode(), note.matiere.getCode());  // ← matiere
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(etudiant.getMatricule(), matiere.getCode());  // ← matiere
    }
    
    @Override
    public String toString() {
        return "Note{etudiant=" + etudiant.getMatricule() + 
               ", matiere=" + matiere.getCode() +  // ← matiere
               ", valeur=" + valeur + 
               ", points=" + points() + "}";
    }
}