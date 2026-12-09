package com.example.annotations;

import java.lang.annotation.*;

/**
 * Annotation CONTENEUR de @Bug.
 * Le compilateur l'utilise automatiquement quand @Bug est répétée.
 *
 * Règles : elle doit avoir un attribut value() de type tableau de @Bug,
 * et sa @Retention / @Target doivent être au moins aussi larges que ceux de @Bug.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Bugs {
    Bug[] value();
}
