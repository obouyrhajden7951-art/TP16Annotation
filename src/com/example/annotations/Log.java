package com.example.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marque une méthode qui doit être journalisée.
 */
@Retention(RetentionPolicy.RUNTIME)   // Lisible à l'exécution par réflexion
@Target(ElementType.METHOD)           // Applicable uniquement aux méthodes
public @interface Log {

    // Message à afficher lors de l'appel
    String message() default "Méthode appelée";

    // Booléen : active ou non un affichage détaillé
    // (types possibles : String, int, boolean, enum, Class, tableaux...)
    boolean verbose() default false;
}