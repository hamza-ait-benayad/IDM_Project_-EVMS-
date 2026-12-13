PRAGMA foreign_keys = ON;
BEGIN;

CREATE TABLE enseignant (
    id INTEGER PRIMARY KEY,
    nom TEXT,
    prenom TEXT,
    email TEXT
);

CREATE TABLE lieu (
    id INTEGER PRIMARY KEY,
    nom TEXT,
    adresse TEXT,
    capacite INTEGER
);

CREATE TABLE participant (
    id INTEGER PRIMARY KEY,
    nom TEXT,
    prenom TEXT,
    email TEXT
);

CREATE TABLE evenement (
    id INTEGER PRIMARY KEY,
    titre TEXT,
    description TEXT,
    date_debut TEXT,
    date_fin TEXT,
    enseignant_id INTEGER NOT NULL REFERENCES enseignant(id),
    lieu_id INTEGER NOT NULL REFERENCES lieu(id)
);

CREATE TABLE inscription (
    id INTEGER PRIMARY KEY,
    date_inscription TEXT,
    statut TEXT,
    evenement_id INTEGER NOT NULL REFERENCES evenement(id),
    participant_id INTEGER NOT NULL REFERENCES participant(id)
);

INSERT INTO enseignant (id, nom, prenom, email)
VALUES (1, 'AIT LAHCEN', 'Youssef', 'y.aitlahcen@uiz.ac.ma');

INSERT INTO enseignant (id, nom, prenom, email)
VALUES (2, 'EL AMRANI', 'Karim', 'k.elamrani@uiz.ac.ma');

INSERT INTO lieu (id, nom, adresse, capacite)
VALUES (1, 'Amphithéâtre A', 'Faculté des Sciences, Agadir', 250);

INSERT INTO lieu (id, nom, adresse, capacite)
VALUES (2, 'Salle Séminaire IT', 'Centre d''Excellence IT, Bloc C', 45);

INSERT INTO participant (id, nom, prenom, email)
VALUES (1, 'Allabouch', 'Anas', 'anas.allabouch@edu.uiz.ac.ma');

INSERT INTO participant (id, nom, prenom, email)
VALUES (2, 'Bennani', 'Sara', 'sara.bennani@edu.uiz.ac.ma');

INSERT INTO participant (id, nom, prenom, email)
VALUES (3, 'Chami', 'Yassine', 'yassine.chami@edu.uiz.ac.ma');

INSERT INTO evenement (id, titre, description, date_debut, date_fin, enseignant_id, lieu_id)
VALUES (1, 'Séminaire Ingénierie Dirigée par les Modèles', 'Introduction avancée aux concepts MDE: EMF, Sirius, Xtext et Acceleo.',
        '2026-12-10T08:00:00Z', '2026-12-10T16:00:00Z', 1, 1);

INSERT INTO evenement (id, titre, description, date_debut, date_fin, enseignant_id, lieu_id)
VALUES (2, 'Workshop Langages Dédiés (DSL) avec Xtext', 'Session pratique sur la définition d''un DSL et la génération de code SQL.',
        '2026-12-15T13:00:00Z', '2026-12-15T17:00:00Z', 2, 2);

INSERT INTO inscription (id, date_inscription, statut, evenement_id, participant_id)
VALUES (1, '2026-12-01T09:00:00Z', 'CONFIRMED', 1, 1);

INSERT INTO inscription (id, date_inscription, statut, evenement_id, participant_id)
VALUES (2, '2026-12-02T10:30:00Z', 'CONFIRMED', 1, 2);

INSERT INTO inscription (id, date_inscription, statut, evenement_id, participant_id)
VALUES (3, '2026-12-05T08:15:00Z', 'PENDING', 2, 1);

INSERT INTO inscription (id, date_inscription, statut, evenement_id, participant_id)
VALUES (4, '2026-12-06T13:45:00Z', 'CONFIRMED', 2, 3);

COMMIT;
