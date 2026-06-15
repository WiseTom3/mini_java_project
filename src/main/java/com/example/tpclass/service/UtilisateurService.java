package com.example.tpclass.service;

import com.example.tpclass.model.Utilisateur;
import com.example.tpclass.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service (couche métier) pour la gestion des utilisateurs.
 * Cette classe contient toute la logique métier de l'application
 * et fait le lien entre les contrôleurs et le repository.
 */
@Service
public class UtilisateurService {

    /**
     * Injection automatique du repository par Spring (injection par constructeur).
     */
    private final UtilisateurRepository utilisateurRepository;

    @Autowired
    public UtilisateurService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    // -------------------------------------------------------
    // Méthodes métier
    // -------------------------------------------------------

    /**
     * Vérifie si les identifiants de connexion sont valides.
     * Compare le login et le mot de passe avec la base de données.
     *
     * @param login    le login saisi par l'utilisateur
     * @param password le mot de passe saisi par l'utilisateur
     * @return true si les identifiants correspondent à un utilisateur existant
     */
    public boolean verifierConnexion(String login, String password) {
        return utilisateurRepository.existsByLoginAndPassword(login, password);
    }

    /**
     * Récupère la liste complète de tous les utilisateurs enregistrés.
     *
     * @return la liste de tous les utilisateurs
     */
    public List<Utilisateur> listerTousLesUtilisateurs() {
        return utilisateurRepository.findAll();
    }

    /**
     * Recherche un utilisateur par son identifiant unique.
     *
     * @param id l'identifiant de l'utilisateur
     * @return l'utilisateur trouvé, ou null si inexistant
     */
    public Utilisateur trouverParId(Long id) {
        Optional<Utilisateur> utilisateur = utilisateurRepository.findById(id);
        return utilisateur.orElse(null);
    }

    /**
     * Enregistre un nouvel utilisateur ou met à jour un utilisateur existant dans la base.
     *
     * @param utilisateur l'objet utilisateur à sauvegarder
     */
    public void sauvegarder(Utilisateur utilisateur) {
        utilisateurRepository.save(utilisateur);
    }

    /**
     * Supprime un utilisateur de la base de données par son identifiant.
     *
     * @param id l'identifiant de l'utilisateur à supprimer
     */
    public void supprimer(Long id) {
        utilisateurRepository.deleteById(id);
    }

    /**
     * Ajoute des données initiales dans la base si elle est vide.
     * Permet d'avoir des utilisateurs de test dès le premier démarrage.
     */
    public void initialiserDonneesTest() {
        if (utilisateurRepository.count() == 0) {
            utilisateurRepository.save(new Utilisateur("admin", "admin123", "Administrateur"));
            utilisateurRepository.save(new Utilisateur("jean.dupont", "pass123", "Jean Dupont"));
            utilisateurRepository.save(new Utilisateur("marie.curie", "pass456", "Marie Curie"));
        }
    }
}
