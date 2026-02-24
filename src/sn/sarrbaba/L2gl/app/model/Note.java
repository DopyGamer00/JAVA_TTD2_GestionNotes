package sn.sarrbaba.L2gl.app.model;

public class Note {
     
    private Etudiant etudiant;
    private Module module;
    private double valeur;
    
   
    public Note(Etudiant etudiant, Module module, double valeur) {
       
        if (etudiant == null) {
            throw new IllegalArgumentException("module peut pas etre nul");
        }
        if (module == null) {
            throw new IllegalArgumentException("module peut pas etre nul");
        }
        
       
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("note comprise entre 0 et 20");
        }
        
        this.etudiant = etudiant;
        this.module = module;
        this.valeur = valeur;
    }
    
   
    public Etudiant getEtudiant() {
        return etudiant;
    }
    
    public Module getModule() {
        return module;
    }
    
    public double getValeur() {
        return valeur;
    }
    
    
    public void setValeur(double valeur) {
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("note comprise entre 0 et 20");
        }
        this.valeur = valeur;
    }
    
   
    public double points() {
        return valeur * module.getCoefficient();
    }
    
    
    public void afficher() {
        System.out.println(etudiant.getNom() + " - " + module.getLibelle() + 
                          " : " + valeur + "/20 (points: " + points() + ")");
    }
    
   
    @Override
    public String toString() {
        return "Note{etudiant=" + etudiant.getMatricule() + 
               ", module=" + module.getCode() + 
               ", valeur=" + valeur + 
               ", points=" + points() + "}";
    }
}