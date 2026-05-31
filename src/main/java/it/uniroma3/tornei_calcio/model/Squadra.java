package it.uniroma3.tornei_calcio.model;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
     @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Squadra other = (Squadra) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }
     @Column(nullable = false)
    private LocalDate annoDiFondazione;
     @Column(nullable = false)
    private String citta;
    @ManyToMany(mappedBy = "squadre",fetch = FetchType.EAGER)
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