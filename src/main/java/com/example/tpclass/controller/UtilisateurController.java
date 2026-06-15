package com.example.tpclass.controller;

import com.example.tpclass.model.Utilisateur;
import com.example.tpclass.service.UtilisateurService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur (C dans MVC) gérant les opérations sur les utilisateurs.
 * Gère l'affichage de la liste, l'ajout et la modification des utilisateurs.
 * Toutes les routes sont protégées : l'utilisateur doit être connecté.
 */
@Controller
@RequestMapping("/utilisateurs")
public class UtilisateurController {

    /**
     * Injection du service métier pour les opérations CRUD.
     */
    private final UtilisateurService utilisateurService;

    @Autowired
    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    // -------------------------------------------------------
    // Méthode utilitaire : vérification de session
    // -------------------------------------------------------

    /**
     * Vérifie si l'utilisateur est bien connecté (session active).
     * Si non connecté, redirige vers la page de login.
     *
     * @param session la session HTTP courante
     * @return null si connecté, ou la chaîne de redirection
     */
    private String verifierSession(HttpSession session) {
        if (session.getAttribute("utilisateurConnecte") == null) {
            return "redirect:/login";
        }
        return null;
    }

    // -------------------------------------------------------
    // Routes GET : affichage des pages
    // -------------------------------------------------------

    /**
     * Affiche la liste complète de tous les utilisateurs.
     * Accessible uniquement si l'utilisateur est connecté.
     *
     * @param session la session HTTP pour vérifier la connexion
     * @param model   le modèle Thymeleaf pour passer la liste à la vue
     * @return la vue "utilisateurs" avec la liste, ou redirection vers login
     */
    @GetMapping
    public String afficherListe(HttpSession session, Model model) {
        // Vérification de la session (protection de la route)
        String redirection = verifierSession(session);
        if (redirection != null) return redirection;

        // Récupérer la liste de tous les utilisateurs depuis la base de données
        List<Utilisateur> listeUtilisateurs = utilisateurService.listerTousLesUtilisateurs();
        model.addAttribute("utilisateurs", listeUtilisateurs);

        // Passer le login de l'utilisateur connecté pour l'afficher dans la navbar
        model.addAttribute("loginConnecte", session.getAttribute("utilisateurConnecte"));

        return "utilisateurs";
    }

    /**
     * Affiche le formulaire d'ajout d'un nouvel utilisateur.
     *
     * @param session la session HTTP pour vérifier la connexion
     * @param model   le modèle avec un objet Utilisateur vide pour le formulaire
     * @return la vue "modifier" avec un formulaire vide, ou redirection vers login
     */
    @GetMapping("/ajouter")
    public String afficherFormulaireAjout(HttpSession session, Model model) {
        // Vérification de la session
        String redirection = verifierSession(session);
        if (redirection != null) return redirection;

        // Passer un objet vide au formulaire (réutilisation de la vue modifier)
        model.addAttribute("utilisateur", new Utilisateur());
        model.addAttribute("modeAjout", true); // Indiquer qu'on est en mode ajout
        model.addAttribute("titre", "Ajouter un utilisateur");
        return "modifier";
    }

    /**
     * Affiche le formulaire de modification d'un utilisateur existant.
     *
     * @param id      l'identifiant de l'utilisateur à modifier
     * @param session la session HTTP pour vérifier la connexion
     * @param model   le modèle avec les données de l'utilisateur à modifier
     * @return la vue "modifier" remplie avec les données, ou redirection
     */
    @GetMapping("/modifier/{id}")
    public String afficherFormulaireModification(
            @PathVariable("id") Long id,
            HttpSession session,
            Model model) {

        // Vérification de la session
        String redirection = verifierSession(session);
        if (redirection != null) return redirection;

        // Chercher l'utilisateur à modifier par son ID
        Utilisateur utilisateur = utilisateurService.trouverParId(id);

        if (utilisateur == null) {
            // Si l'utilisateur n'existe pas, retourner à la liste avec un message
            return "redirect:/utilisateurs";
        }

        model.addAttribute("utilisateur", utilisateur);
        model.addAttribute("modeAjout", false); // Mode modification
        model.addAttribute("titre", "Modifier l'utilisateur");
        return "modifier";
    }

    // -------------------------------------------------------
    // Routes POST : traitement des formulaires
    // -------------------------------------------------------

    /**
     * Traite la soumission du formulaire d'ajout d'un nouvel utilisateur.
     * Enregistre le nouvel utilisateur dans la base de données.
     *
     * @param utilisateur l'objet Utilisateur rempli depuis le formulaire (liaison automatique)
     * @param session     la session HTTP pour vérifier la connexion
     * @return redirection vers la liste des utilisateurs
     */
    @PostMapping("/ajouter")
    public String ajouterUtilisateur(
            @ModelAttribute("utilisateur") Utilisateur utilisateur,
            HttpSession session) {

        // Vérification de la session
        String redirection = verifierSession(session);
        if (redirection != null) return redirection;

        // Sauvegarder le nouvel utilisateur en base de données
        utilisateurService.sauvegarder(utilisateur);

        // Retourner à la liste après l'ajout
        return "redirect:/utilisateurs";
    }

    /**
     * Traite la soumission du formulaire de modification d'un utilisateur.
     * Met à jour les données de l'utilisateur dans la base de données.
     *
     * @param id          l'identifiant de l'utilisateur à modifier
     * @param utilisateur les nouvelles données venant du formulaire
     * @param session     la session HTTP pour vérifier la connexion
     * @return redirection vers la liste des utilisateurs
     */
    @PostMapping("/modifier/{id}")
    public String modifierUtilisateur(
            @PathVariable("id") Long id,
            @ModelAttribute("utilisateur") Utilisateur utilisateur,
            HttpSession session) {

        // Vérification de la session
        String redirection = verifierSession(session);
        if (redirection != null) return redirection;

        // S'assurer que l'ID de l'utilisateur est bien défini avant la sauvegarde
        utilisateur.setId(id);

        // Mettre à jour l'utilisateur en base de données
        utilisateurService.sauvegarder(utilisateur);

        // Retourner à la liste après la modification
        return "redirect:/utilisateurs";
    }

    /**
     * Supprime un utilisateur de la base de données.
     * Disponible via un formulaire POST (bouton supprimer dans la liste).
     *
     * @param id      l'identifiant de l'utilisateur à supprimer
     * @param session la session HTTP pour vérifier la connexion
     * @return redirection vers la liste des utilisateurs
     */
    @PostMapping("/supprimer/{id}")
    public String supprimerUtilisateur(
            @PathVariable("id") Long id,
            HttpSession session) {

        // Vérification de la session
        String redirection = verifierSession(session);
        if (redirection != null) return redirection;

        // Supprimer l'utilisateur de la base de données
        utilisateurService.supprimer(id);

        // Retourner à la liste
        return "redirect:/utilisateurs";
    }
}
