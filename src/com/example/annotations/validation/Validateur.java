package com.example.annotations.validation;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Moteur de validation générique : inspecte par réflexion les champs
 * d'un objet quelconque et applique les règles décrites par les annotations.
 */
public class Validateur {

    /**
     * @param obj l'objet à valider (n'importe quelle classe)
     * @return la liste des messages d'erreur (vide si l'objet est valide)
     */
    public List<String> valider(Object obj) {
        // Liste qui accumulera toutes les erreurs détectées
        List<String> erreurs = new ArrayList<>();

        // Récupère la classe réelle de l'objet passé en paramètre
        Class<?> clazz = obj.getClass();

        // Parcourt tous les champs déclarés, y compris les private
        for (Field field : clazz.getDeclaredFields()) {

            Object value = null;
            try {
                // Les champs sont private : on lève temporairement la
                // restriction d'accès pour pouvoir les lire
                field.setAccessible(true);

                // Lit la valeur actuelle du champ pour cet objet précis
                value = field.get(obj);
            } catch (IllegalAccessException e) {
                // Lecture impossible : on signale et on passe au champ suivant
                erreurs.add("Accès refusé au champ " + field.getName());
                continue;
            }

            // ----- Règle @NotNull -----
            if (field.isAnnotationPresent(NotNull.class)) {
                if (value == null) {
                    // On récupère le message personnalisable de l'annotation
                    NotNull notNull = field.getAnnotation(NotNull.class);
                    erreurs.add(notNull.message() + " (champ: " + field.getName() + ")");
                }
            }

            // ----- Règle @Length -----
            // "value instanceof String" est aussi faux si value == null :
            // un champ null n'est donc pas contrôlé par @Length
            // (c'est le rôle de @NotNull).
            if (field.isAnnotationPresent(Length.class) && value instanceof String) {
                Length length = field.getAnnotation(Length.class);
                String strValue = (String) value;

                // Vérifie que la longueur est dans l'intervalle [min, max]
                if (strValue.length() < length.min() || strValue.length() > length.max()) {
                    erreurs.add(length.message() + " (champ: " + field.getName() + ")");
                }
            }
        }

        return erreurs;
    }
}