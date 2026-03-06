package sn.sarrbaba.L2gl.app.model;

import java.util.Objects;  

public class Note {
    private final Etudiant etudiant;
    //  Module : Matiere
    private final Matiere matiere;  
    private double valeur;

    //  Module : Matiere
    public Note(Etudiant etudiant, Matiere matiere, double valeur) {  
        if (etudiant == null) {
            throw new IllegalArgumentException("L'étudiant ne peut pas être null");
        }
        //  Module : Matiere
        if (matiere == null) {  
            throw new IllegalArgumentException("La matière ne peut pas être null");
        }
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit être entre 0 et 20");
        }
        
        this.etudiant = etudiant;
         //  Module :Matiere
        this.matiere = matiere; 
        this.valeur = valeur;
    }
    
    public Etudiant getEtudiant() {
        return etudiant;
    }
    
     //  getModule :getMatiere
    public Matiere getMatiere() { 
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
        //  matiere au lieu de module
        return valeur * matiere.getCoefficient();  
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Note note = (Note) obj;
        return Objects.equals(etudiant.getMatricule(), note.etudiant.getMatricule()) &&
        //  matiere
               Objects.equals(matiere.getCode(), note.matiere.getCode());  
    }
    
    @Override
    public int hashCode() {
        //  matiere
        return Objects.hash(etudiant.getMatricule(), matiere.getCode());  
    }
    
    @Override
    public String toString() {
        return "Note{etudiant=" + etudiant.getMatricule() + 
        //  matiere
               ", matiere=" + matiere.getCode() +  
               ", valeur=" + valeur + 
               ", points=" + points() + "}";
    }
}