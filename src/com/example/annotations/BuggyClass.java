package com.example.annotations;

// Deux @Bug sur la même classe : le compilateur les regroupe en coulisses
// dans un @Bugs({ @Bug(...), @Bug(...) }).
@Bug(id = 1001, description = "Erreur d'affichage", status = "FIXED")
@Bug(id = 1002, description = "Lenteur au démarrage", status = "OPEN")
public class BuggyClass {
    // Classe volontairement vide : seules les annotations nous intéressent
}