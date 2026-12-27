-- Module visionnage : ou l'eleve s'est arrete dans la video de chaque lecon.

CREATE TABLE visionnage (
    eleve_id           BIGINT    NOT NULL REFERENCES utilisateur (id) ON DELETE CASCADE,
    lecon_id           BIGINT    NOT NULL REFERENCES lecon (id) ON DELETE CASCADE,
    position_secondes  INTEGER   NOT NULL DEFAULT 0 CHECK (position_secondes >= 0),
    est_termine        BOOLEAN   NOT NULL DEFAULT FALSE,
    date_dernier_acces TIMESTAMP NOT NULL DEFAULT now(),
    PRIMARY KEY (eleve_id, lecon_id)
);
CREATE INDEX idx_visionnage_lecon ON visionnage (lecon_id);
