-- Créer la base de données si elle n'existe pas encore
CREATE DATABASE IF NOT EXISTS tp_utilisateurs
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- Sélectionner la base de données
USE tp_utilisateurs;

-- Table des utilisateurs
-- (JPA/Hibernate peut la créer automatiquement,
--  mais voici le script pour référence)
CREATE TABLE IF NOT EXISTS utilisateurs (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    login       VARCHAR(100) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    nom_complet VARCHAR(200),
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Données de test initiales
-- (Spring Boot les insère aussi au démarrage si la table est vide)
INSERT IGNORE INTO utilisateurs (login, password, nom_complet) VALUES
    ('admin',        'admin123',  'Administrateur'),
    ('jean.dupont',  'pass123',   'Jean Dupont'),
    ('marie.curie',  'pass456',   'Marie Curie');

-- Vérifier le contenu de la table
SELECT * FROM utilisateurs;
