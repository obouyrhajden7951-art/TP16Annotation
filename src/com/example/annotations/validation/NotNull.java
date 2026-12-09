package com.example.annotations.validation;

import java.lang.annotation.*;

/**
 * Indique qu'un champ ne doit pas être null.
 */
@Retention(RetentionPolicy.RUNTIME)  // Nécessaire : le validateur la lit à l'exécution
@Target(ElementType.FIELD)           // Applicable uniquement aux attributs (champs)
public @interface NotNull {

    // Message d'erreur renvoyé si la règle est violée
    String message() default "Ce champ ne peut pas être nul";
}