package com.example.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marque une méthode dont on veut mesurer le temps d'exécution.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Loggable {

    // Préfixe affiché devant chaque ligne de log (ex : [LOG], [PERF]...)
    String prefix() default "LOG";
}