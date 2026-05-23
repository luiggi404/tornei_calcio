package it.uniroma3.tornei_calcio.model;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Squadra{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private String nome;
     @Column(nullable = false)
    private LocalDate annoDiFondazione;
     @Column(nullable = false)
    private String citta;
    @ManyToMany(mappedBy = "squadra")
    private List<Torneo> tornei;
    @OneToMany(mappedBy = "squadra")
    private List<Giocatore> giocatori;
    @OneToMany(mappedBy = "squadra")
    private List<Partita> awayPartite;
    @OneToMany(mappedBy = "squadra")
    private List<Partita> homePartite;
}