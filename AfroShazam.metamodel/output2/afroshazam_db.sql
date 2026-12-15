-- Script DDL généré automatiquement par Acceleo 4 pour afroshazam_db
CREATE DATABASE IF NOT EXISTS afroshazam_db;
USE afroshazam_db;

CREATE TABLE IF NOT EXISTS artiste (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(150) NOT NULL,
    pays_origine VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS morceau (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titre VARCHAR(200) NOT NULL,
    duree_secondes INT NOT NULL,
    empreinte_audio TEXT NOT NULL,
    genre VARCHAR(50) NOT NULL,
    artiste_id INT NOT NULL
);

CREATE TABLE IF NOT EXISTS parole (
    id INT PRIMARY KEY AUTO_INCREMENT,
    texte TEXT NOT NULL,
    langue VARCHAR(50) NOT NULL,
    seconde_debut INT NOT NULL,
    morceau_id INT NOT NULL
);

CREATE TABLE IF NOT EXISTS session_reconnaissance (
    id INT PRIMARY KEY AUTO_INCREMENT,
    score_confiance FLOAT NOT NULL,
    extrait_audio TEXT NOT NULL,
    morceau_detecte_id INT NOT NULL
);

