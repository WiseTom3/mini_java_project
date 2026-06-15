package com.example.tpclass;

import com.example.tpclass.service.UtilisateurService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Classe principale de l'application Spring Boot.
 * Point d'entrée du programme : démarre le serveur web embarqué (Tomcat).
 *
 * L'annotation SpringBootApplication active automatiquement :
 *   - Configuration : classe de configuration Spring
 *   - EnableAutoConfiguration : configuration automatique selon les dépendances
 *   - ComponentScan : scan des composants (Controller, Service, Repository)
 */
@SpringBootApplication
public class TpclassApplication {

    /**
     * Méthode principale Java - lance l'application Spring Boot.
     *
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(TpclassApplication.class, args);
    }

    /**
     * Initialise des données de test au démarrage de l'application.
     * S'exécute une seule fois si la base de données est vide.
     * Crée 3 utilisateurs par défaut pour pouvoir tester le login.
     *
     * @param utilisateurService le service injecté par Spring
     * @return un CommandLineRunner exécuté au démarrage
     */
    @Bean
    public CommandLineRunner initialiserDonnees(UtilisateurService utilisateurService) {
        return args -> {
            utilisateurService.initialiserDonneesTest();
            System.out.println("=== Application démarrée ! Accédez à : http://localhost:8081 ===");
            System.out.println("=== Identifiants de test : admin / admin123 ===");
        };
    }
}
