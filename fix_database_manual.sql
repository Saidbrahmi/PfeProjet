-- Script à exécuter manuellement dans MySQL pour corriger la colonne statut_rendez_vous
-- Ouvrez MySQL Workbench ou phpMyAdmin et exécutez ces commandes :

USE sante;

-- Modifier la taille de la colonne statut_rendez_vous pour accepter les valeurs de l'enum
ALTER TABLE rendezvous MODIFY COLUMN statut_rendez_vous VARCHAR(20);

-- Vérifier que la modification a été appliquée
DESCRIBE rendezvous;

-- Optionnel : Vérifier les valeurs actuelles
SELECT DISTINCT statut_rendez_vous FROM rendezvous;



































