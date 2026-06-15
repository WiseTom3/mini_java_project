package com.example.tpclass.controller;

import com.example.tpclass.service.UtilisateurService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Contrôleur (C dans MVC) gérant les actions liées à la connexion.
 * Gère l'affichage du formulaire de login et la vérification des identifiants.
 */
@Controller
public class LoginController {

    /**
     * Injection du service métier pour la vérification des identifiants.
     */
    private final UtilisateurService utilisateurService;

    @Autowired
    public LoginController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    // -------------------------------------------------------
    // Routes GET : affichage des pages
    // -------------------------------------------------------

    /**
     * Affiche la page de connexion (formulaire login + password).
     * Si l'utilisateur est déjà connecté (session active), il est redirigé vers la liste.
     *
     * @param session la session HTTP courante
     * @return le nom de la vue Thymeleaf "login"
     */
    @GetMapping("/")
    public String afficherPageLogin(HttpSession session) {
        // Vérifier si l'utilisateur est déjà connecté
        if (session.getAttribute("utilisateurConnecte") != null) {
            return "redirect:/utilisateurs";
        }
        return "login";
    }

    /**
     * Alias pour la route "/" pointant vers la page de login.
     */
    @GetMapping("/login")
    public String afficherLogin(HttpSession session) {
        if (session.getAttribute("utilisateurConnecte") != null) {
            return "redirect:/utilisateurs";
        }
        return "login";
    }

    // -------------------------------------------------------
    // Routes POST : traitement des formulaires
    // -------------------------------------------------------

    /**
     * Traite la soumission du formulaire de connexion.
     * Vérifie le login et le mot de passe, puis redirige selon le résultat.
     *
     * @param login    le login saisi dans le formulaire
     * @param password le mot de passe saisi dans le formulaire
     * @param session  la session HTTP pour stocker l'état de connexion
     * @param model    le modèle Thymeleaf pour passer des données à la vue
     * @return redirection vers la liste ou retour au login avec un message d'erreur
     */
    @PostMapping("/login")
    public String traiterLogin(
            @RequestParam("login") String login,
            @RequestParam("password") String password,
            HttpSession session,
            Model model) {

        // Vérifier les identifiants dans la base de données
        boolean identifiantsValides = utilisateurService.verifierConnexion(login, password);

        if (identifiantsValides) {
            // Stocker le login dans la session pour savoir que l'utilisateur est connecté
            session.setAttribute("utilisateurConnecte", login);
            // Rediriger vers la liste des utilisateurs
            return "redirect:/utilisateurs";
        } else {
            // Retourner à la page de login avec un message d'erreur
            model.addAttribute("erreur", "Login ou mot de passe incorrect. Veuillez réessayer.");
            return "login";
        }
    }

    /**
     * Déconnecte l'utilisateur en invalidant la session courante.
     * Redirige vers la page de login.
     *
     * @param session la session HTTP à invalider
     * @return redirection vers la page de login
     */
    @GetMapping("/deconnexion")
    public String deconnecter(HttpSession session) {
        // Supprimer toutes les données de la session
        session.invalidate();
        return "redirect:/login";
    }
}
