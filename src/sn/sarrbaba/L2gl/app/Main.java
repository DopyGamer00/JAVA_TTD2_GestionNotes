package sn.sarrbaba.L2gl.app;

import sn.sarrbaba.L2gl.app.model.Etudiant;
import sn.sarrbaba.L2gl.app.model.Module;
import sn.sarrbaba.L2gl.app.model.Note;

public class Main {
    public static void main(String[] args) {
        System.out.println("TD2 OK - Java fonctionne");
        System.out.println();
        
        // QUESTION 1: Test classe Etudiant
        System.out.println("=== TEST CLASSE ETUDIANT ===");
        
        // QUESTION 2: Création d'étudiants
        Etudiant e1 = new Etudiant("2026-001", "Sarr Baba");
        Etudiant e2 = new Etudiant("2026-002");
        Etudiant e3 = new Etudiant("2026-003", "Diop Fatou");
        
        // QUESTION 2: Appel de afficher()
        System.out.println("Affichage des étudiants:");
        e1.afficher();
        e2.afficher();
        e3.afficher();
        
        // QUESTION 3: Test setter
        System.out.println();
        System.out.println("Test setter:");
        e2.setNom("Fall Aminata");
        System.out.print("Après modification: ");
        e2.afficher();
        
        // QUESTION 5: Test classe Module
        System.out.println();
        System.out.println("=== TEST CLASSE MODULE ===");
        Module m1 = new Module("JAVA", "Programmation Java", 2.0);
        Module m2 = new Module("MATH", "Mathématiques", 3.5);
        
        System.out.println("Affichage des modules:");
        m1.afficher();
        m2.afficher();
        
        // QUESTION 6: Test classe Note
        System.out.println();
        System.out.println("=== TEST CLASSE NOTE ===");
        Note n1 = new Note(e1, m1, 17.5);
        Note n2 = new Note(e2, m2, 14.0);
        
        System.out.println("Affichage des notes:");
        n1.afficher();
        System.out.println();
        n2.afficher();
        
        // QUESTION 6: Test méthode points()
        System.out.println();
        System.out.println("Test méthode points():");
        System.out.println(e1.getNom() + " points: " + n1.points());
        System.out.println(e2.getNom() + " points: " + n2.points());
        
        // QUESTION 7: Test toString()
        System.out.println();
        System.out.println("=== TEST TOSTRING() ===");
        System.out.println("e1: " + e1);
        System.out.println("m1: " + m1);
        System.out.println("n1: " + n1);
        
        // QUESTION 3,5,6: Test cas invalides
        System.out.println();
        System.out.println("=== TEST CAS INVALIDES ===");
        
        // Test etudiant null
        try {
            Note n3 = new Note(null, m1, 15);
        } catch (IllegalArgumentException e) {
            System.out.println("Etudiant null: " + e.getMessage());
        }
        
        // Test note >20
        try {
            Note n4 = new Note(e1, m1, 25);
        } catch (IllegalArgumentException e) {
            System.out.println("Note 25: " + e.getMessage());
        }
        
        // Test coefficient negatif
        try {
            Module m3 = new Module("TEST", "Test", -2.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Coef negatif: " + e.getMessage());
        }
        
        // QUESTION 10: Bilan avec compteur static
        System.out.println();
        System.out.println("=== BILAN (static compteur) ===");
        System.out.println("Etudiants créés: " + Etudiant.getCompteur());
        System.out.println("Dernière note: " + n2.getValeur() + "/20");
        System.out.println("Points: " + n2.points());
    }
}