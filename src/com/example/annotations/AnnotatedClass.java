package com.example.annotations;

/**
 * Classe de test sur laquelle on applique nos annotations.
 */

// On renseigne les attributs avec la syntaxe nom = valeur.
// Les attributs omis prennent leur valeur par défaut.
@Author(name = "Jean Dupont", date = "2024-05-20")
public class AnnotatedClass {

    public void afficherInfo() {
        System.out.println("Classe annotée par @Author");
    }

    /**
     * Méthode annotée avec @Log (ajoutée à l'étape 8).
     * message et verbose sont lus plus tard par AnnotationProcessor.
     */
    @Log(message = "Initialisation", verbose = true)
    public void init() {
        System.out.println("Init...");
    }

    public static void main(String[] args) {
        // L'annotation n'a AUCUN effet sur l'exécution normale :
        // elle ne sert que si du code la lit par réflexion.
        new AnnotatedClass().afficherInfo();
    }
}