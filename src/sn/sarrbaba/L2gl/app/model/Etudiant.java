package sn.sarrbaba.L2gl.app.model;

public class Etudiant {
    
    private String matricule;
    private String nom;
    
  
    private static int compteur = 0;
    
    
    public Etudiant(String matricule, String nom) {
       
        if (matricule == null || matricule.trim().isEmpty()) {
            throw new IllegalArgumentException("Le matricule ne peut pas etre null ou vide");
        }
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas etre null ou vide");
        }
        this.matricule = matricule;
        this.nom = nom;
        
     
        compteur++;
    }
    
   
    public Etudiant(String matricule) {
        this(matricule, "Inconnu");
    }
    
    
    public String getMatricule() {
        return matricule;
    }
    
    public String getNom() {
        return nom;
    }
  
    public void setNom(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas etre null ou vide");
        }
        this.nom = nom;
    }
    
    
    public static int getCompteur() {
        return compteur;
    }
    
    
    public void afficher() {
        System.out.println(matricule + " - " + nom);
    }
    
   
    @Override
    public String toString() {
        return "Etudiant{matricule=" + matricule + ", nom=" + nom + "}";
    }
}