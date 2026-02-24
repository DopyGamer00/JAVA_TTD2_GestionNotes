package sn.sarrbaba.L2gl.app.model;

public class Module {
   
    private String code;
    private String libelle;
    private double coefficient;
    
    
    public Module(String code, String libelle, double coefficient) {
       
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Le code ne peut pas etre null ou vide");
        }
        if (libelle == null || libelle.trim().isEmpty()) {
            throw new IllegalArgumentException("Le libellé ne peut pas etre null ou vide");
        }
     
        if (coefficient <= 0) {
            throw new IllegalArgumentException("Le coefficient doit être positif");
        }
        this.code = code;
        this.libelle = libelle;
        this.coefficient = coefficient;
    }
    
  
    public Module(String code, String libelle) {
        this(code, libelle, 1.0);
    }
    
   
    public String getCode() {
        return code;
    }
    
    public String getLibelle() {
        return libelle;
    }
    
    public double getCoefficient() {
        return coefficient;
    }
    
   
    public void afficher() {
        System.out.println(code + " - " + libelle + " (coef: " + coefficient + ")");
    }
    
   
    @Override
    public String toString() {
        return "Module{code=" + code + ", libelle=" + libelle + ", coefficient=" + coefficient + "}";
    }
}