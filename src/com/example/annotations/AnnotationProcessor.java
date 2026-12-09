package com.example.annotations;

import java.lang.reflect.Method;

/**
 * Lit les annotations à l'exécution grâce à l'API de réflexion.
 * Cette classe regroupe les traitements des étapes 6, 8 et 11.
 */
public class AnnotationProcessor {

    /**
     * Étape 6 : lit l'annotation @Author placée sur une classe.
     *
     * @param clazz l'objet Class représentant la classe à analyser
     *              (Class<?> = "n'importe quelle classe")
     */
    public static void processClass(Class<?> clazz) {
        System.out.println("Analyse de la classe: " + clazz.getName());

        // Vérifie si l'annotation @Author est présente sur la classe.
        // Cela ne fonctionne que si @Retention(RUNTIME) a été déclaré.
        if (clazz.isAnnotationPresent(Author.class)) {

            // Récupère l'instance de l'annotation pour lire ses attributs
            Author author = clazz.getAnnotation(Author.class);

            // On lit les attributs comme on appelle des méthodes
            System.out.println("Auteur: " + author.name());
            System.out.println("Date: " + author.date());
        } else {
            System.out.println("Aucune annotation @Author trouvée.");
        }
    }

    /**
     * Étape 8 : parcourt les méthodes d'une classe et repère celles
     * annotées avec @Log.
     */
    public static void processMethods(Class<?> clazz) {
        System.out.println("\n--- Méthodes annotées @Log ---");

        // getDeclaredMethods() retourne toutes les méthodes DÉCLARÉES dans
        // la classe (publiques, privées...), mais pas celles héritées.
        for (Method method : clazz.getDeclaredMethods()) {

            // On ne traite que les méthodes portant @Log
            if (method.isAnnotationPresent(Log.class)) {
                Log log = method.getAnnotation(Log.class);

                System.out.println("Méthode: " + method.getName());
                System.out.println("Message: " + log.message());
                System.out.println("Verbose: " + log.verbose());
            }
        }
    }

    /**
     * Étape 11 : lit les annotations répétables @Bug.
     * @param <A>
     */
    public static <A> void processBugs(Class<?> clazz) {
        System.out.println("\n--- Bugs détectés ---");

        // getAnnotationsByType() gère les annotations répétables :
        // il "déballe" automatiquement le conteneur @Bugs et renvoie
        // un tableau de tous les @Bug (même s'il n'y en a qu'un seul).
        //
        // ATTENTION : getAnnotation(Bug.class) renverrait null s'il y a
        // plusieurs @Bug, car ils sont alors enveloppés dans @Bugs.
        Bug[] bugs = clazz.getAnnotation((Class<A>) Bug.class);

        // Aucun bug annoté : on informe et on sort de la méthode
        if (bugs.length == 0) {
            System.out.println("Aucun bug trouvé.");
            return;
        }

        // Affichage de chaque bug
        for (Bug bug : bugs) {
            System.out.println("ID: " + bug.id()
                    + " | Statut: " + bug.status()
                    + " | " + bug.description());
        }
    }

    public static void main(String[] args) {
        // Test des trois traitements
        processClass(AnnotatedClass.class);
        processMethods(AnnotatedClass.class);
        processBugs(BuggyClass.class);
    }
    /**
     * Liste les méthodes annotées @Loggable d'une classe.
     */
    public static void processLoggable(Class<?> clazz) {
        System.out.println("\n--- Méthodes annotées @Loggable ---");
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Loggable.class)) {
                // Affiche le nom de la méthode et son préfixe de log
                System.out.println(method.getName()
                        + " (préfixe: " + method.getAnnotation(Loggable.class).prefix() + ")");
            }
        }
    }
}