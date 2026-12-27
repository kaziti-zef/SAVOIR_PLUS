-- Deux nouveaux roles : superadministrateur et enseignant.
ALTER TABLE utilisateur DROP CONSTRAINT utilisateur_role_check;
ALTER TABLE utilisateur ADD CONSTRAINT utilisateur_role_check
    CHECK (role IN ('ELEVE', 'ENSEIGNANT', 'ADMIN', 'SUPER_ADMIN'));
