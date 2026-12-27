-- A lancer UNE fois, avec le compte administrateur de PostgreSQL.
-- Cree l'utilisateur et la base vide. Les tables sont creees par Flyway au demarrage du backend.
-- psql -U postgres -v mdp=VOTRE_MOT_DE_PASSE -f scripts/creer_base.sql
CREATE USER savoirplus WITH PASSWORD :'mdp';
CREATE DATABASE savoirplus OWNER savoirplus ENCODING 'UTF8' TEMPLATE template0;
