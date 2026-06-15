package com.example.tpclass.repository;

import com.example.tpclass.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository (couche d'accès aux données) pour l'entité Utilisateur.
 * Hérite de JpaRepository qui fournit automatiquement les opérations CRUD de base :
 * findAll(), findById(), save(), deleteById(), etc.
 */
@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    /**
     * Recherche un utilisateur par son login.
     * Utilisé pour la vérification lors de la connexion.
     *
     * @param login le login à rechercher
     * @return un Optional contenant l'utilisateur s'il existe, sinon vide
     */
    Optional<Utilisateur> findByLogin(String login);

    /**
     * Vérifie si un utilisateur existe avec le login ET le mot de passe donnés.
     * Utilisé pour l'authentification sur la page de login.
     *
     * @param login    le login saisi
     * @param password le mot de passe saisi
     * @return true si la combinaison login/password est valide
     */
    boolean existsByLoginAndPassword(String login, String password);
}
