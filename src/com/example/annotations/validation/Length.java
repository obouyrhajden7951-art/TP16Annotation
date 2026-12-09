package com.example.annotations.validation;

import java.lang.annotation.*;

/**
 * Impose une longueur minimale et/ou maximale à un champ de type String.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Length {

    // Longueur minimale (0 par défaut = pas de minimum)
    int min() default 0;

    // Longueur maximale (Integer.MAX_VALUE par défaut = pas de maximum)
    int max() default Integer.MAX_VALUE;

    // Message d'erreur
    String message() default "Longueur invalide";
}