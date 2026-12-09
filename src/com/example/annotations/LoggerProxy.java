package com.example.annotations;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * Intercepte l'appel d'une méthode par réflexion :
 * si elle porte @Loggable, on journalise l'heure d'appel et la durée.
 */
public class LoggerProxy {

    /**
     * Appelle la méthode "nomMethode" de l'objet "cible" en la journalisant
     * si elle est annotée @Loggable.
     *
     * @param cible       l'objet sur lequel appeler la méthode
     * @param nomMethode  le nom de la méthode (sans paramètres dans cet exemple)
     * @return la valeur retournée par la méthode (null si void)
     */
    public static Object invoquer(Object cible, String nomMethode) throws Exception {

        // Retrouve la méthode par son nom (ici : sans paramètre)
        Method method = cible.getClass().getDeclaredMethod(nomMethode);

        // Si la méthode n'est pas annotée, on l'exécute simplement
        if (!method.isAnnotationPresent(Loggable.class)) {
            return method.invoke(cible);
        }

        // Lecture du préfixe défini dans l'annotation
        Loggable loggable = method.getAnnotation(Loggable.class);
        String prefix = loggable.prefix();

        // Heure d'appel (en millisecondes depuis 1970)
        long debut = System.currentTimeMillis();
        System.out.println("[" + prefix + "] Appel de " + nomMethode
                + " à " + new java.util.Date(debut));

        try {
            // Exécution réelle de la méthode par réflexion
            return method.invoke(cible);
        } catch (InvocationTargetException e) {
            // Si la méthode lève une exception, invoke() l'enveloppe :
            // on relance l'exception d'origine pour plus de clarté
            throw (Exception) e.getCause();
        } finally {
            // "finally" garantit l'affichage de la durée, même en cas d'erreur
            long duree = System.currentTimeMillis() - debut;
            System.out.println("[" + prefix + "] " + nomMethode
                    + " terminée en " + duree + " ms");
        }
    }
}