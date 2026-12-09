package com.example.annotations.validation;

/**
 * Modèle de données dont les champs portent des règles de validation.
 * Les annotations DÉCRIVENT les règles ; c'est Validateur qui les APPLIQUE.
 */
public class Utilisateur {

    // Obligatoire ET entre 3 et 50 caractères
    @NotNull
    @Length(min = 3, max = 50)
    private String nom;

    // Obligatoire (pas de contrainte de longueur)
    @NotNull
    private String email;

    // Pas @NotNull : peut être null, mais si présent, 8 caractères minimum
    @Length(min = 8)
    private String motDePasse;

    // Constructeur : initialise les trois champs
    public Utilisateur(String nom, String email, String motDePasse) {
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasse;
    }

    // --- Getters et setters classiques ---
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
}