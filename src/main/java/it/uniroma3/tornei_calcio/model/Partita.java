package it.uniroma3.tornei_calcio.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Partita {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private LocalDateTime dataEora;
    @Column(nullable = false)
    private String luogo;
    private Integer goalsHome;
    private Integer goalsAway;
    @Enumerated(EnumType.STRING)
    private Stato stato;
    @ManyToOne
    private Torneo torneo;
    @ManyToOne
    private Squadra awayTeam;
    @ManyToOne
    private Squadra homeTeam;
    @ManyToOne
    private Arbitro arbitro;
}
