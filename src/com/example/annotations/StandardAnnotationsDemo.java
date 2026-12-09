package com.example.annotations;

/**
 * Démonstration des trois annotations standard de java.lang :
 * @Override, @Deprecated et @SuppressWarnings.
 */
public class StandardAnnotationsDemo {

    /**
     * @Deprecated : indique que cette méthode est obsolète.
     * Le compilateur (et l'IDE) afficheront un avertissement
     * (souvent le nom est barré) chaque fois qu'elle sera appelée.
     * On la garde généralement pour la compatibilité ascendante.
     */
    @Deprecated
    public void ancienneMethode() {
        System.out.println("Méthode obsolète");
    }

    /**
     * @Override : demande au compilateur de vérifier que cette méthode
     * redéfinit bien une méthode de la classe parente (ici Object).
     * Si on se trompait de nom (ex : "tostring"), la compilation échouerait,
     * ce qui évite des bugs silencieux.
     */
    @Override
    public String toString() {
        return "StandardAnnotationsDemo";
    }

    /**
     * @SuppressWarnings("deprecation") : demande au compilateur de ne pas
     * afficher l'avertissement lié à l'utilisation d'une méthode dépréciée.
     * À utiliser avec parcimonie : on masque une information utile.
     */
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        // Création d'une instance de la classe
        StandardAnnotationsDemo demo = new StandardAnnotationsDemo();

        // Appel de la méthode dépréciée : sans @SuppressWarnings,
        // l'IDE afficherait un avertissement ici
        demo.ancienneMethode();

        // Affichage de l'objet : appelle automatiquement toString()
        System.out.println(demo);
    }
}
