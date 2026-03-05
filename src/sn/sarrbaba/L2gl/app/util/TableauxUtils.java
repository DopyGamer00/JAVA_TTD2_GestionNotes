package sn.sarrbaba.L2gl.app.util;  // Nouveau package utilitaire

/**
 * QUESTION 9: Classe utilitaire avec méthode générique
 * Recherche d'élément dans un tableau
 */
public class TableauxUtils {
    
    /**
     * Méthode générique pour trouver l'indice d'un élément dans un tableau
     * @param tab Le tableau à parcourir
     * @param cible L'élément recherché
     * @return L'indice ou -1 si non trouvé
     */
    public static <T> int indexOf(T[] tab, T cible) {
        if (tab == null) {
            return -1;
        }
        
        for (int i = 0; i < tab.length; i++) {
            if (cible == null) {
                if (tab[i] == null) {
                    return i;
                }
            } else {
                if (cible.equals(tab[i])) {
                    return i;
                }
            }
        }
        return -1;
    }
}