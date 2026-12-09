package com.example.annotations.validation;

import java.util.List;

/**
 * Teste le validateur avec un cas valide et deux cas invalides.
 */
public class ValidationTest {

    public static void main(String[] args) {
        // Une seule instance du validateur suffit pour tous les tests
        Validateur validateur = new Validateur();

        // Cas 1 : tout est correct -> la liste d'erreurs doit être vide
        Utilisateur u1 = new Utilisateur("Alice", "alice@example.com", "password123");
        List<String> erreurs1 = validateur.valider(u1);
        System.out.println("Utilisateur 1 valide: " + erreurs1.isEmpty());

        // Cas 2 : nom de 2 caractères (< min = 3) -> erreur de longueur
        Utilisateur u2 = new Utilisateur("Al", "al@example.com", "password123");
        List<String> erreurs2 = validateur.valider(u2);
        System.out.println("Erreurs pour u2: " + erreurs2);

        // Cas 3 : email null -> erreur @NotNull
        Utilisateur u3 = new Utilisateur("Bob", null, "password123");
        List<String> erreurs3 = validateur.valider(u3);
        System.out.println("Erreurs pour u3: " + erreurs3);
    }
}