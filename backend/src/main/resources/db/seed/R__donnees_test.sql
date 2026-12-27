-- Donnees de test communes a toute l'equipe. Chargees en profil "dev" seulement.
-- Flyway relance ce fichier chaque fois qu'il change.
-- ATTENTION : il VIDE toutes les tables avant de les remplir.
-- Les id sont ecrits a la main pour que chacun ait les memes en local.

TRUNCATE systeme_educatif, type_enseignement, cycle, specialite, classe, matiere, programme, chapitre,
         utilisateur, lecon, commentaire, lecon_aimee, lecon_enregistree, notification, visionnage,
         formule, paiement, abonnement;

INSERT INTO systeme_educatif (id, nom) VALUES
    (1, 'Francophone'),
    (2, 'Anglophone');

INSERT INTO type_enseignement (id, code, nom, systeme_id) VALUES
    (1, 'ESG', 'Enseignement secondaire général', 1),
    (2, 'EST', 'Enseignement secondaire technique', 1),
    (3, 'GEN', 'General Education', 2);

INSERT INTO cycle (id, nom, ordre, type_enseignement_id) VALUES
    (1, 'Premier cycle', 1, 1),
    (2, 'Second cycle', 2, 1),
    (3, 'Premier cycle', 1, 2),
    (4, 'Second cycle', 2, 2),
    (5, 'First cycle', 1, 3),
    (6, 'Second cycle', 2, 3);

INSERT INTO specialite (id, code, nom) VALUES
    (1, 'C', 'Mathématiques et sciences physiques'),
    (2, 'D', 'Mathématiques et sciences de la vie et de la terre'),
    (3, 'CG', 'Comptabilité et gestion'),
    (4, 'ACA', 'Action et communication administratives'),
    (5, 'F3', 'Électrotechnique');

INSERT INTO classe (id, code, nom, ordre, cycle_id, specialite_id) VALUES
    (1, '6E', '6e', 1, 1, NULL),
    (2, '5E', '5e', 2, 1, NULL),
    (3, '4E', '4e', 3, 1, NULL),
    (4, '3E', '3e', 4, 1, NULL),
    (5, 'TLE', 'Tle C', 3, 2, 1),
    (6, 'TLE', 'Tle D', 3, 2, 2),
    (7, '1A', '1ère année technique', 1, 3, NULL),
    (8, 'TLE', 'Tle CG', 3, 4, 3),
    (9, 'TLE', 'Tle ACA', 3, 4, 4),
    (10, 'TLE', 'Tle F3', 3, 4, 5),
    (11, 'F1', 'Form 1', 1, 5, NULL),
    (12, 'US', 'Upper Sixth', 2, 6, NULL);

INSERT INTO matiere (id, code, nom, systeme_id) VALUES
    (1, 'MATH', 'Mathématiques', 1),
    (2, 'FR', 'Français', 1),
    (3, 'SVT', 'Sciences de la vie et de la terre', 1),
    (4, 'COMPTA', 'Comptabilité', 1),
    (5, 'MATHS', 'Mathematics', 2),
    (6, 'PMATHS', 'Pure Mathematics', 2),
    (7, 'FMATHS', 'Further Mathematics', 2);

-- Un programme = une matiere dans UNE classe.
INSERT INTO programme (id, classe_id, matiere_id) VALUES
    (1, 1, 1),    -- 6e, maths
    (2, 1, 2),    -- 6e, francais
    (3, 1, 3),    -- 6e, SVT
    (4, 2, 1),    -- 5e, maths
    (5, 5, 1),    -- Tle C, maths
    (6, 8, 4),    -- Tle CG, comptabilite
    (7, 7, 1),    -- 1ere annee technique, maths
    (8, 11, 5),   -- Form 1, Mathematics
    (9, 12, 6),   -- Upper Sixth, Pure Mathematics
    (10, 12, 7);  -- Upper Sixth, Further Mathematics

INSERT INTO chapitre (id, titre, ordre, programme_id) VALUES
    (1, 'Les nombres entiers', 1, 1),
    (2, 'Les fractions', 2, 1),
    (3, 'La phrase', 1, 2),
    (4, 'Les êtres vivants', 1, 3),
    (5, 'Les nombres relatifs', 1, 4),
    (6, 'Les nombres complexes', 1, 5),
    (7, 'Le bilan', 1, 6),
    (8, 'Whole numbers', 1, 8),
    (9, 'Matrices', 1, 10),
    (10, 'Les fractions', 1, 7);

-- Comptes de test : le mot de passe commun est indique dans le README.
INSERT INTO utilisateur (id, role, nom, prenom, email, mot_de_passe_hache, telephone, actif, classe_id)
SELECT id, role, nom, prenom, email,
       '$2a$10$KRmgUAIfNYvV3CZXKv5yUODOBAZKSM/qAtOT2I8vayZEYZo3YfP6a', telephone, actif, classe_id
FROM (VALUES
    (1, 'ADMIN', 'Savoir+', 'Admin', 'admin@savoirplus.test', '600000001', TRUE, NULL),
    (2, 'ELEVE', 'Ndiaye', 'Awa', 'eleve@savoirplus.test', '600000002', TRUE, 1),
    (3, 'ELEVE', 'Mbarga', 'Paul', 'technique@savoirplus.test', '600000003', TRUE, 7),
    (4, 'ELEVE', 'Tabe', 'Grace', 'anglophone@savoirplus.test', '600000004', TRUE, 12),
    (5, 'ELEVE', 'Essomba', 'Marc', 'desactive@savoirplus.test', '600000005', FALSE, 1),
    (6, 'SUPER_ADMIN', 'Savoir+', 'Superadmin', 'superadmin@savoirplus.test', '600000006', TRUE, NULL),
    (7, 'ENSEIGNANT', 'Fotso', 'Claire', 'enseignant@savoirplus.test', '600000007', TRUE, NULL)
) AS u (id, role, nom, prenom, email, telephone, actif, classe_id);

-- La meme video de demonstration libre de droits (MDN, 5 secondes) sert pour toutes les lecons.
-- Dates relatives a aujourd'hui, pour que la page "nouveautes" ait toujours du contenu.
INSERT INTO lecon (id, titre, description, url_video, duree_secondes, ordre, statut, est_gratuite, nb_vues,
                   date_creation, date_publication, chapitre_id, administrateur_id)
SELECT id, titre, description,
       'https://interactive-examples.mdn.mozilla.net/media/cc0-videos/flower.mp4', 5, ordre, statut, est_gratuite,
       nb_vues, now() - make_interval(days => age_jours + 1),
       CASE WHEN statut = 'PUBLIEE' THEN now() - make_interval(days => age_jours) END, chapitre_id, 1
FROM (VALUES
    (1, 'Lire et écrire un nombre entier', 'Unités, dizaines, centaines : bien placer chaque chiffre.', 1, 'PUBLIEE', TRUE, 120, 29, 1),
    (2, 'Comparer des nombres entiers', 'Ranger des nombres du plus petit au plus grand.', 2, 'PUBLIEE', TRUE, 85, 27, 1),
    (3, 'Comprendre une fraction', 'Numérateur, dénominateur et partage en parts égales.', 1, 'PUBLIEE', TRUE, 210, 9, 2),
    (4, 'Additionner deux fractions', 'Mettre au même dénominateur puis additionner.', 2, 'PUBLIEE', TRUE, 64, 2, 2),
    (5, 'Multiplier deux fractions', 'Leçon en préparation.', 3, 'BROUILLON', TRUE, 0, 1, 2),
    (6, 'Le sujet et le verbe', 'Reconnaître le sujet et accorder le verbe.', 1, 'PUBLIEE', TRUE, 47, 5, 3),
    (7, 'Classer les êtres vivants', 'Observer les points communs pour former des groupes.', 1, 'PUBLIEE', TRUE, 33, 4, 4),
    (8, 'Additionner des nombres relatifs', 'La règle des signes, avec une droite graduée.', 1, 'PUBLIEE', TRUE, 58, 7, 5),
    (9, 'Forme algébrique d''un nombre complexe', 'Partie réelle, partie imaginaire et conjugué.', 1, 'PUBLIEE', FALSE, 91, 3, 6),
    (10, 'Lire un bilan', 'Actif, passif et équilibre du bilan.', 1, 'PUBLIEE', FALSE, 39, 6, 7),
    (11, 'Place value', 'Units, tens and hundreds.', 1, 'PUBLIEE', TRUE, 22, 5, 8),
    (12, 'Multiplying two matrices', 'Rows by columns, step by step.', 1, 'PUBLIEE', TRUE, 17, 1, 9),
    (13, 'Comprendre une fraction', 'Numérateur, dénominateur et partage en parts égales.', 1, 'PUBLIEE', TRUE, 12, 8, 10)
) AS l (id, titre, description, ordre, statut, est_gratuite, nb_vues, age_jours, chapitre_id);

INSERT INTO commentaire (id, contenu, date_creation, statut, auteur_id, lecon_id, parent_id) VALUES
    (1, 'Peut-on additionner trois fractions de la même façon ?', now() - INTERVAL '1 day', 'VISIBLE', 2, 4, NULL),
    (2, 'Oui : on met les trois au même dénominateur.', now() - INTERVAL '20 hours', 'VISIBLE', 1, 4, 1),
    (3, 'Commentaire masqué par la modération.', now() - INTERVAL '3 hours', 'MASQUE', 2, 3, NULL);

INSERT INTO lecon_aimee (eleve_id, lecon_id) VALUES (2, 4), (2, 3), (3, 13);

INSERT INTO lecon_enregistree (eleve_id, lecon_id) VALUES (2, 6), (2, 7);

INSERT INTO visionnage (eleve_id, lecon_id, position_secondes, est_termine, date_dernier_acces) VALUES
    (2, 3, 5, TRUE, now() - INTERVAL '2 days'),
    (2, 4, 2, FALSE, now() - INTERVAL '1 hour');

INSERT INTO notification (id, message, est_lue, date_creation, eleve_id, lecon_id) VALUES
    (1, 'Nouvelle leçon : Additionner deux fractions', FALSE, now() - INTERVAL '2 days', 2, 4),
    (2, 'Nouvelle leçon : Classer les êtres vivants', TRUE, now() - INTERVAL '4 days', 2, 7);

INSERT INTO formule (id, nom, prix_fcfa, duree_jours) VALUES
    (1, 'Mensuelle', 2000, 30),
    (2, 'Annuelle', 15000, 365);

INSERT INTO paiement (id, reference, montant_fcfa, operateur, numero_telephone, statut, date_paiement, eleve_id, formule_id) VALUES
    (1, 'TEST-0001', 2000, 'MTN_MOMO', '600000002', 'REUSSI', now() - INTERVAL '10 days', 2, 1),
    (2, 'TEST-0002', 2000, 'ORANGE_MONEY', '600000003', 'ECHOUE', now() - INTERVAL '1 day', 3, 1);

INSERT INTO abonnement (id, date_debut, date_fin, paiement_id) VALUES
    (1, CURRENT_DATE - 10, CURRENT_DATE + 20, 1);

-- Les prochains id crees par l'application commencent a 1000 : aucun conflit avec ceux ci-dessus.
DO $$
DECLARE t TEXT;
BEGIN
    FOREACH t IN ARRAY ARRAY['systeme_educatif', 'type_enseignement', 'cycle', 'specialite', 'classe', 'matiere',
        'programme', 'chapitre', 'utilisateur', 'lecon', 'commentaire', 'notification', 'formule', 'paiement',
        'abonnement']
    LOOP
        EXECUTE format('ALTER TABLE %I ALTER COLUMN id RESTART WITH 1000', t);
    END LOOP;
END $$;
