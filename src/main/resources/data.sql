-- Création de la base de données
CREATE DATABASE IF NOT EXISTS stage_platform;
USE stage_platform;

-- Insertion des rôles
INSERT INTO roles (name, description) VALUES
                                          ('ADMIN', 'Administrateur complet du système'),
                                          ('STUDENT', 'Étudiant pouvant postuler aux stages'),
                                          ('COMPANY', 'Entreprise pouvant publier des offres');

-- Insertion d'un administrateur par défaut
INSERT INTO users (email, password, nom, prenom, enabled, created_at, updated_at) VALUES
    ('admin@stageplatform.com', '$2a$10$rLkVu7.UZ9IfoNcJQwD2oO8Np6YVqLpVfZR3j9ZwZ3qR9y7qR8qR2', 'Admin', 'System', true, NOW(), NOW());

-- Assignation du rôle ADMIN
INSERT INTO user_roles (user_id, role_id) VALUES (1, 1);

-- Insertion d'un étudiant test
INSERT INTO users (email, password, nom, prenom, telephone, enabled, created_at, updated_at) VALUES
    ('etudiant@test.com', '$2a$10$rLkVu7.UZ9IfoNcJQwD2oO8Np6YVqLpVfZR3j9ZwZ3qR9y7qR8qR2', 'Dupont', 'Jean', '0612345678', true, NOW(), NOW());

INSERT INTO students (id, adresse, specialite, niveau_etude, user_id) VALUES
    (2, '123 Rue de Paris, 75001 Paris', 'Informatique', 'Master 2', 2);

INSERT INTO user_roles (user_id, role_id) VALUES (2, 2);

-- Insertion d'une entreprise test
INSERT INTO users (email, password, nom, prenom, telephone, enabled, created_at, updated_at) VALUES
    ('entreprise@test.com', '$2a$10$rLkVu7.UZ9IfoNcJQwD2oO8Np6YVqLpVfZR3j9ZwZ3qR9y7qR8qR2', 'TechCorp', 'Manager', '0145678923', true, NOW(), NOW());

INSERT INTO companies (id, raison_sociale, adresse, secteur_activite, description, user_id) VALUES
    (3, 'TechCorp Solutions', '456 Avenue de la Tech, 75002 Paris', 'Technologie', 'Entreprise spécialisée dans le développement logiciel', 3);

INSERT INTO user_roles (user_id, role_id) VALUES (3, 3);