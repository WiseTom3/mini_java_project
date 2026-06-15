package com.example.tpclass.model;

import jakarta.persistence.*;

/**
 * Modèle (M dans MVC) représentant un utilisateur de l'application.
 * Cette classe est mappée à la table "utilisateurs" dans la base de données MySQL.
 */
@Entity
@Table(name = "utilisateurs")
public class Utilisateur {

    /**
     * Identifiant unique de l'utilisateur, généré automatiquement par la base de données.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Login de l'utilisateur (ex : "admin", "jean.dupont").
     * Ne peut pas être nul et doit être unique.
     */
    @Column(nullable = false, unique = true)
    private String login;

    /**
     * Mot de passe de l'utilisateur stocké en base de données.
     */
    @Column(nullable = false)
    private String password;

    /**
     * Nom complet de l'utilisateur (ex : "Jean Dupont").
     */
    @Column(name = "nom_complet")
    private String nomComplet;

    // -------------------------------------------------------
    // Constructeurs
    // -------------------------------------------------------

    /** Constructeur par défaut requis par JPA. */
    public Utilisateur() {}

    /**
     * Constructeur avec tous les champs principaux.
     *
     * @param login      le login de l'utilisateur
     * @param password   le mot de passe
     * @param nomComplet le nom complet
     */
    public Utilisateur(String login, String password, String nomComplet) {
        this.login = login;
        this.password = password;
        this.nomComplet = nomComplet;
    }

    // -------------------------------------------------------
    // Getters et Setters
    // -------------------------------------------------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNomComplet() {
        return nomComplet;
    }

    public void setNomComplet(String nomComplet) {
        this.nomComplet = nomComplet;
    }

    /**
     * Représentation textuelle de l'objet Utilisateur (utile pour le débogage).
     */
    @Override
    public String toString() {
        return "Utilisateur{id=" + id + ", login='" + login + "', nomComplet='" + nomComplet + "'}";
    }
}
