package sn.sarrbaba.L2gl.app;

import sn.sarrbaba.L2gl.app.model.*;
import sn.sarrbaba.L2gl.app.util.TableauxUtils;

public class Main {
    public static void main(String[] args) {
        // TEST SIMPLE POUR VOIR SI ÇA MARCHE
        System.out.println("========================================");
        System.out.println("🚀 LE PROGRAMME COMMENCE !");
        System.out.println("========================================\n");
        
        try {
            // ====================================================
            // TEST 0: Vérification de base
            // ====================================================
            System.out.println("✅ ÉTAPE 0: Création des objets...");
            
            Etudiant e1 = new Etudiant("2026-001", "Sarr Baba", "sarr@univ.edu");
            System.out.println("   Étudiant e1 créé: " + e1.getNom());
            
            Enseignant prof1 = new Enseignant("S12345", "Pr. Diop", "diop@univ.edu");
            System.out.println("   Enseignant prof1 créé: " + prof1.getNom());
            
            Matiere m1 = new Matiere("JAVA", "Programmation Java", 2.0);
            Matiere m2 = new Matiere("MATH", "Mathématiques", 3.5);
            System.out.println("   Matières créées: " + m1.getCode() + ", " + m2.getCode());
            
            System.out.println("\n✅ TOUS LES OBJETS CRÉÉS AVEC SUCCÈS !\n");
            
            // ====================================================
            // QUESTION 1: Personne abstraite + héritage
            // ====================================================
            System.out.println("=== QUESTION 1: PERSONNE ABSTRAITE ===");
            System.out.println("Étudiant rôle: " + e1.role());
            System.out.println("Enseignant rôle: " + prof1.role());
            
            // Test polymorphisme
            Personne p1 = e1;
            Personne p2 = prof1;
            System.out.println("p1 rôle: " + p1.role());
            System.out.println("p2 rôle: " + p2.role());
            
            // ====================================================
            // QUESTION 2: Surcharge vs Redéfinition
            // ====================================================
            System.out.println("\n=== QUESTION 2: SURCHARGE VS REDÉFINITION ===");
            
            Etudiant etu = new Etudiant("2026-002", "Fall Aminata", "fall@univ.edu");
            Personne p = etu;
            
            System.out.println("1. etu.identite(): " + etu.identite());
            System.out.println("2. etu.identite(\"INFO\"): " + etu.identite("INFO"));
            System.out.println("3. p.identite(): " + p.identite());
            
            // ====================================================
            // QUESTION 3: Interface Affichable
            // ====================================================
            System.out.println("\n=== QUESTION 3: INTERFACE AFFICHABLE ===");
            
            Affichable[] elements = {e1, etu, m1, m2, prof1};
            
            System.out.println("Affichage polymorphique (Affichable[]):");
            for (Affichable a : elements) {
                System.out.println("  " + a.afficher());
            }
            
            // ====================================================
            // QUESTION 4: Note + invariants
            // ====================================================
            System.out.println("\n=== QUESTION 4: NOTE + INVARIANTS ===");
            
            Note n1 = new Note(e1, m1, 17.5);
            Note n2 = new Note(etu, m2, 8.5);
            Note n3 = new Note(e1, m2, 14.0);
            
            System.out.println("n1: " + n1.getValeur() + "/20 - " + n1.mention() + " - Validée: " + n1.estValidee());
            System.out.println("n2: " + n2.getValeur() + "/20 - " + n2.mention() + " - Validée: " + n2.estValidee());
            System.out.println("n3: " + n3.getValeur() + "/20 - " + n3.mention() + " - Validée: " + n3.estValidee());
            
            // Test modification
            n2.setValeur(12.5);
            System.out.println("n2 après correction: " + n2.getValeur() + "/20 - " + n2.mention());
            
            // ====================================================
            // QUESTION 6: equals/hashCode
            // ====================================================
            System.out.println("\n=== QUESTION 6: EQUALS/HASHCODE ===");
            
            Etudiant eA = new Etudiant("2026-001", "Sarr Baba", "sarr@univ.edu");
            Etudiant eB = new Etudiant("2026-001", "Sarr Baba (copie)", "autre@mail.com");
            Etudiant eC = new Etudiant("2026-003", "Diop", "diop@univ.edu");
            
            System.out.println("eA == eA: " + (eA == eA));
            System.out.println("eA.equals(eB): " + eA.equals(eB) + " (même matricule)");
            System.out.println("eA.equals(eC): " + eA.equals(eC));
            System.out.println("eA.hashCode(): " + eA.hashCode());
            System.out.println("eB.hashCode(): " + eB.hashCode());
            
            // Test Note equals
            Note nA = new Note(eA, m1, 15.0);
            Note nB = new Note(eA, m1, 18.5);
            System.out.println("nA.equals(nB): " + nA.equals(nB) + " (même identité, valeur différente)");
            
            // ====================================================
            // QUESTION 7: TableauxUtils
            // ====================================================
            System.out.println("\n=== QUESTION 7: TABLEAUXUTILS.INDEXOF ===");
            
            Etudiant[] tableauEtudiants = {e1, etu, eC};
            int index = TableauxUtils.indexOf(tableauEtudiants, eA);
            System.out.println("Index de eA: " + index);
            
            Matiere[] matieres = {m1, m2};
            System.out.println("Index de m1: " + TableauxUtils.indexOf(matieres, m1));
            
            // ====================================================
            // QUESTION 8: Duo générique
            // ====================================================
            System.out.println("\n=== QUESTION 8: DUO GÉNÉRIQUE ===");
            
            Duo<Matiere, Double> noteMatiere = new Duo<>(m1, 17.5);
            Duo<String, Etudiant> identifiantEtudiant = new Duo<>("CL001", e1);
            Duo<Etudiant, String> inverse = new Duo<>(e1, "CL001");
            
            System.out.println("Duo<Matiere, Double>: " + noteMatiere);
            System.out.println("Duo<String, Etudiant>: " + identifiantEtudiant);
            System.out.println("Duo<Etudiant, String> vs Duo<String, Etudiant> equals: " 
                              + inverse.equals(identifiantEtudiant));
            
            // ====================================================
            // QUESTION 10: Registre
            // ====================================================
            System.out.println("\n=== QUESTION 10: REGISTRE ===");
            
            Registre<Etudiant> registreEtudiants = new Registre<>(5);
            registreEtudiants.ajouter(e1);
            registreEtudiants.ajouter(etu);
            registreEtudiants.ajouter(eC);
            
            System.out.println("Registre taille: " + registreEtudiants.taille());
            
            Etudiant trouve = registreEtudiants.chercherParId("2026-001");
            System.out.println("Recherche 2026-001: " + (trouve != null ? trouve.getNom() : "null"));
            
            try {
                registreEtudiants.ajouter(eA);  // Doublon
            } catch (IllegalArgumentException ex) {
                System.out.println("Exception doublon: " + ex.getMessage());
            }
            
            // ====================================================
            // QUESTION 11: Méthode final carte()
            // ====================================================
            System.out.println("\n=== QUESTION 11: CARTE() FINAL ===");
            
            System.out.println("Carte étudiant:");
            System.out.println(e1.carte());
            System.out.println("\nCarte enseignant:");
            System.out.println(prof1.carte());
            
            System.out.println("\n========================================");
            System.out.println("🏁 FIN DU PROGRAMME - TOUT EST OK !");
            System.out.println("========================================");
            
        } catch (Exception e) {
            System.out.println("\n❌ ERREUR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}