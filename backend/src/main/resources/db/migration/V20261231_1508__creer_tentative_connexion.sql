-- Echecs de connexion de suite, c'est necessaire pour bloquer un e-mail pendant un temps limite.
-- Pas de cle etrangere vers utilisateur : on compte aussi les echecs sur un e-mail inconnu,
-- si On n'agit pas ainsi, le blocage revelerait quels comptes existent.

CREATE TABLE tentative_connexion (
    email          VARCHAR(255) PRIMARY KEY, -- en minuscules
    nb_echecs      INTEGER      NOT NULL CHECK (nb_echecs > 0),
    dernier_echec  TIMESTAMP    NOT NULL,
    fin_blocage    TIMESTAMP                 -- NULL : pas de blocage
);
