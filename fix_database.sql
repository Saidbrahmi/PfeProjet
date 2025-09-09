-- Script pour corriger la taille de la colonne statut_rendez_vous
-- Exécutez ce script dans votre base de données MySQL

USE sante;

-- Modifier la taille de la colonne statut_rendez_vous pour accepter les valeurs de l'enum
ALTER TABLE rendezvous MODIFY COLUMN statut_rendez_vous VARCHAR(20);

-- Vérifier que la modification a été appliquée
DESCRIBE rendezvous;



































