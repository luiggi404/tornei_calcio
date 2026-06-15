-- =========================================================================
-- 1. PULIZIA TOTALE E AZZERAMENTO DELLE SEQUENZE (ID)
-- =========================================================================
-- Svuota le tabelle, azzera i contatori e segue a catena tutti i vincoli
TRUNCATE TABLE commento, partita, torneo_squadre, giocatore, torneo, squadra, arbitro, utente, credenziali RESTART IDENTITY CASCADE;

-- =========================================================================
-- 2. UTENTI E CREDENZIALI (Password di test pre-cifrata con BCrypt: "password")
-- =========================================================================
-- Usiamo gli ID 999 e 1000 per evitare sovrapposizioni con le sequenze di Hibernate

-- 1. Inseriamo gli utenti (Struttura corretta senza colonna ruolo)
INSERT INTO utente (id, username, password) VALUES 
(999, 'admin', '$2a$10$/Li1PYQWWk/WUlIugbnh6eSfekS2scRQl5OovkfWtX2Ygb0/vkpPe'),
(1000, 'user', '$2a$10$GVvQmYguHtoVVey/2lMp7eKWmjWo8887D01t/jkunMeYBmpxT3u1W');

-- 2. Inseriamo le credenziali con la colonna 'role' stringa mappata sui corrispettivi utenti
INSERT INTO credenziali (id, username, password, role, utente_id) VALUES 
(999, 'admin', '$2a$10$/Li1PYQWWk/WUlIugbnh6eSfekS2scRQl5OovkfWtX2Ygb0/vkpPe', 'ADMIN', 999),
(1000, 'user', '$2a$10$GVvQmYguHtoVVey/2lMp7eKWmjWo8887D01t/jkunMeYBmpxT3u1W', 'DEFAULT', 1000);

-- 3. Chiudiamo la relazione bidirezionale OneToOne
UPDATE utente SET credenziali_id = 999 WHERE id = 999;
UPDATE utente SET credenziali_id = 1000 WHERE id = 1000;

-- =========================================================================
-- 3. ARBITRI
-- =========================================================================
INSERT INTO arbitro (id, nome, cognome, codice_arbitrariale) VALUES 
(1, 'Marco', 'Rossi', 1001),
(2, 'Luigi', 'Bianchi', 1002),
(3, 'Carlo', 'Verdi', 1003);

-- =========================================================================
-- 4. SQUADRE
-- =========================================================================
INSERT INTO squadra (id, nome, anno_di_fondazione, citta) VALUES 
(1, 'Juventus', '1897-11-01', 'Torino'),
(2, 'Milan', '1899-12-16', 'Milano'),
(3, 'Inter', '1908-03-09', 'Milano'),
(4, 'Roma', '1927-07-22', 'Roma'),
(5, 'Napoli', '1926-08-25', 'Napoli'),
(6, 'Lazio', '1900-01-09', 'Roma');

-- =========================================================================
-- 5. TORNEI
-- =========================================================================
INSERT INTO torneo (id, nome, anno, descrizione) VALUES 
(1, 'Serie A 2024', '2024-08-01', 'Campionato italiano di Serie A'),
(2, 'Coppa Italia 2024', '2024-09-15', 'Torneo a eliminazione diretta'),
(3, 'Champions League 2024/25', '2024-09-17', 'Massima competizione calcistica europea per club');

-- =========================================================================
-- 6. TORNEO_SQUADRE (Tabella di giunzione ManyToMany)
-- =========================================================================
INSERT INTO torneo_squadre (tornei_id, squadre_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6),
(2, 1), (2, 3), (2, 5),
(3, 1), (3, 2), (3, 3), (3, 5);

-- =========================================================================
-- 7. GIOCATORI
-- =========================================================================
INSERT INTO giocatore (id, nome, cognome, data_nascita, altezza, ruolo, squadra_id) VALUES
(1, 'Cristiano', 'Ronaldo', '1985-02-05', 187, 'ATTACCANTE', 1),
(2, 'Paolo', 'Maldini', '1968-06-26', 186, 'DIFENSORE', 2),
(3, 'Javier', 'Zanetti', '1973-08-10', 178, 'CENTROCAMPISTA', 3),
(4, 'Francesco', 'Totti', '1976-09-27', 180, 'ATTACCANTE', 4),
(5, 'Lorenzo', 'Insigne', '1991-06-04', 163, 'ATTACCANTE', 5),
(6, 'Gianluigi', 'Buffon', '1978-01-28', 192, 'PORTIERE', 1);

-- =========================================================================
-- 8. PARTITE
-- =========================================================================
INSERT INTO partita (id, data_eora, luogo, goals_home, goals_away, stato, torneo_id, home_team_id, away_team_id, arbitro_id) VALUES
(1, '2024-09-01 20:45:00', 'Allianz Stadium', 2, 1, 'PLAYED', 1, 1, 2, 1),
(2, '2024-09-08 18:00:00', 'San Siro', 0, 0, 'PLAYED', 1, 3, 4, 2),
(3, '2024-09-15 20:45:00', 'Stadio Olimpico', 3, 2, 'PLAYED', 1, 4, 5, 3),
(4, '2024-10-01 20:45:00', 'Maradona', NULL, NULL, 'SCHEDULED', 2, 5, 1, 1);

INSERT INTO partita (id, data_eora, luogo, goals_home, goals_away, stato, torneo_id, home_team_id, away_team_id, arbitro_id) VALUES
-- Serie A 2024 (torneo 1) - giornate 4 e 5
(5, '2024-09-22 15:00:00', 'Stadio Olimpico', 1, 3, 'PLAYED', 1, 6, 1, 2),
(6, '2024-09-22 18:00:00', 'San Siro', 2, 2, 'PLAYED', 1, 2, 5, 3),
(7, '2024-09-29 15:00:00', 'San Siro', NULL, NULL, 'SCHEDULED', 1, 3, 6, 1),
(8, '2024-09-29 18:00:00', 'Stadio Olimpico', NULL, NULL, 'SCHEDULED', 1, 4, 2, 2),
(9, '2024-10-06 15:00:00', 'Maradona', NULL, NULL, 'SCHEDULED', 1, 5, 3, 3),
(10, '2024-10-06 20:45:00', 'Allianz Stadium', NULL, NULL, 'SCHEDULED', 1, 1, 4, 1),
-- Coppa Italia 2024 (torneo 2) - quarti e semifinale
(11, '2024-10-08 20:45:00', 'Allianz Stadium', NULL, NULL, 'SCHEDULED', 2, 1, 3, 2),
(12, '2024-10-22 20:45:00', 'San Siro', NULL, NULL, 'SCHEDULED', 2, 3, 5, 3),
-- Champions League 2024/25 (torneo 3) - prima giornata e ritorno
(13, '2024-09-17 21:00:00', 'Allianz Stadium', 2, 1, 'PLAYED', 3, 1, 2, 1),
(14, '2024-09-18 21:00:00', 'San Siro', 1, 1, 'PLAYED', 3, 3, 5, 2),
(15, '2024-10-01 21:00:00', 'San Siro', NULL, NULL, 'SCHEDULED', 3, 2, 3, 3),
(16, '2024-10-02 21:00:00', 'Maradona', NULL, NULL, 'SCHEDULED', 3, 5, 1, 1);

-- =========================================================================
-- 9. COMMENTI
-- =========================================================================
-- Allineati con gli ID utenti corretti (999 e 1000)
INSERT INTO commento (id, testo, data, utente_id, partita_id) VALUES
(1, 'Che gran bella partita all Allianz!', '2024-09-01 23:00:00', 999, 1),
(2, 'Pareggio noioso a San Siro...', '2024-09-08 20:00:00', 1000, 2);

-- =========================================================================
-- 10. RESET SEQUENZE
-- =========================================================================
SELECT setval('utente_seq',      (SELECT MAX(id) FROM utente));
SELECT setval('credenziali_seq', (SELECT MAX(id) FROM credenziali));
SELECT setval('arbitro_seq',     (SELECT MAX(id) FROM arbitro));
SELECT setval('squadra_seq',     (SELECT MAX(id) FROM squadra));
SELECT setval('torneo_seq',      (SELECT MAX(id) FROM torneo));
SELECT setval('giocatore_seq',   (SELECT MAX(id) FROM giocatore));
SELECT setval('partita_seq',     (SELECT MAX(id) FROM partita));
SELECT setval('commento_seq',    (SELECT MAX(id) FROM commento));
