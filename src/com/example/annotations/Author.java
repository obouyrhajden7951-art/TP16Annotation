package com.example.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation personnalisée pour documenter l'auteur d'une classe.
 * Une annotation se déclare avec @interface (c'est une sorte d'interface spéciale).
 */

// @Retention : définit jusqu'à quand l'annotation est conservée.
//   - SOURCE  : uniquement dans le code source (supprimée à la compilation)
//   - CLASS   : présente dans le .class, mais pas lisible à l'exécution (défaut)
//   - RUNTIME : présente dans le .class ET lisible par réflexion à l'exécution
@Retention(RetentionPolicy.RUNTIME)

// @Target : définit où l'annotation peut être placée.
// ElementType.TYPE = classes, interfaces, enums.
@Target(ElementType.TYPE)
public @interface Author {

    // Un attribut d'annotation ressemble à une méthode sans paramètre.
    // "default" fournit une valeur si l'attribut n'est pas précisé à l'utilisation.
    String name() default "Anonyme";

    // Date sous forme de texte (les annotations n'acceptent que des types limités :
    // primitifs, String, Class, enum, annotation, et tableaux de ces types)
    String date() default "2023-01-01";
}