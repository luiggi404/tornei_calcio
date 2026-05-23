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
    @ManyToMany(mappedBy = "squadre")
    private List<Torneo> tornei;
    @OneToMany(mappedBy = "squadra")
    private List<Giocatore> giocatori;
    @OneToMany(mappedBy = "awayTeam")
    private List<Partita> awayPartite;
    @OneToMany(mappedBy = "homeTeam")
    private List<Partita> homePartite;
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public LocalDate getAnnoDiFondazione() {
        return annoDiFondazione;
    }
    public void setAnnoDiFondazione(LocalDate annoDiFondazione) {
        this.annoDiFondazione = annoDiFondazione;
    }
    public String getCitta() {
        return citta;
    }
    public void setCitta(String citta) {
        this.citta = citta;
    }
    public List<Torneo> getTornei() {
        return tornei;
    }
    public void setTornei(List<Torneo> tornei) {
        this.tornei = tornei;
    }
    public List<Giocatore> getGiocatori() {
        return giocatori;
    }
    public void setGiocatori(List<Giocatore> giocatori) {
        this.giocatori = giocatori;
    }
    public List<Partita> getAwayPartite() {
        return awayPartite;
    }
    public void setAwayPartite(List<Partita> awayPartite) {
        this.awayPartite = awayPartite;
    }
    public List<Partita> getHomePartite() {
        return homePartite;
    }
    public void setHomePartite(List<Partita> homePartite) {
        this.homePartite = homePartite;
    }
}