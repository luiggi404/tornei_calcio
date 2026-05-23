DELETE FROM partita;
DELETE FROM torneo_squadre;
DELETE FROM giocatore;
DELETE FROM torneo;
DELETE FROM squadra;
DELETE FROM arbitro;

INSERT INTO arbitro (id, nome, cognome, codice_arbitrariale) VALUES 
(1, 'Marco', 'Rossi', 1001),
(2, 'Luigi', 'Bianchi', 1002),
(3, 'Carlo', 'Verdi', 1003);

INSERT INTO squadra (id, nome, anno_di_fondazione, citta) VALUES 
(1, 'Juventus', '1897-11-01', 'Torino'),
(2, 'Milan', '1899-12-16', 'Milano'),
(3, 'Inter', '1908-03-09', 'Milano'),
(4, 'Roma', '1927-07-22', 'Roma'),
(5, 'Napoli', '1926-08-25', 'Napoli'),
(6, 'Lazio', '1900-01-09', 'Roma');

INSERT INTO torneo (id, nome, anno, descrizione) VALUES 
(1, 'Serie A 2024', '2024-08-01', 'Campionato italiano di Serie A'),
(2, 'Coppa Italia 2024', '2024-09-15', 'Torneo a eliminazione diretta');

INSERT INTO torneo_squadre (tornei_id, squadre_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6),
(2, 1), (2, 3), (2, 5);

INSERT INTO giocatore (id, nome, cognome, data_nascita, altezza, ruolo, squadra_id) VALUES
(1, 'Cristiano', 'Ronaldo', '1985-02-05', 187, 'ATTACCANTE', 1),
(2, 'Paolo', 'Maldini', '1968-06-26', 186, 'DIFENSORE', 2),
(3, 'Javier', 'Zanetti', '1973-08-10', 178, 'CENTROCAMPISTA', 3),
(4, 'Francesco', 'Totti', '1976-09-27', 180, 'ATTACCANTE', 4),
(5, 'Lorenzo', 'Insigne', '1991-06-04', 163, 'ATTACCANTE', 5),
(6, 'Gianluigi', 'Buffon', '1978-01-28', 192, 'PORTIERE', 1);

INSERT INTO partita (id, data_eora, luogo, goals_home, goals_away, stato, torneo_id, home_team_id, away_team_id, arbitro_id) VALUES
(1, '2024-09-01 20:45:00', 'Allianz Stadium', 2, 1, 'PLAYED', 1, 1, 2, 1),
(2, '2024-09-08 18:00:00', 'San Siro', 0, 0, 'PLAYED', 1, 3, 4, 2),
(3, '2024-09-15 20:45:00', 'Stadio Olimpico', 3, 2, 'PLAYED', 1, 4, 5, 3),
(4, '2024-10-01 20:45:00', 'Maradona', NULL, NULL, 'SCHEDULED', 2, 5, 1, 1);