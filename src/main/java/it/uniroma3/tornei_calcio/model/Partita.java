package it.uniroma3.tornei_calcio.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotNull;

@Entity
public class Partita {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    @NotNull(message = "La data e ora della partita sono obbligatorie")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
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
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public LocalDateTime getDataEora() {
        return dataEora;
    }
    public void setDataEora(LocalDateTime dataEora) {
        this.dataEora = dataEora;
    }
    public String getLuogo() {
        return luogo;
    }
    public void setLuogo(String luogo) {
        this.luogo = luogo;
    }
    public Integer getGoalsHome() {
        return goalsHome;
    }
    public void setGoalsHome(Integer goalsHome) {
        this.goalsHome = goalsHome;
    }
    public Integer getGoalsAway() {
        return goalsAway;
    }
    public void setGoalsAway(Integer goalsAway) {
        this.goalsAway = goalsAway;
    }
    public Stato getStato() {
        return stato;
    }
    public void setStato(Stato stato) {
        this.stato = stato;
    }
    public Torneo getTorneo() {
        return torneo;
    }
    public void setTorneo(Torneo torneo) {
        this.torneo = torneo;
    }
    public Squadra getAwayTeam() {
        return awayTeam;
    }
    public void setAwayTeam(Squadra awayTeam) {
        this.awayTeam = awayTeam;
    }
    public Squadra getHomeTeam() {
        return homeTeam;
    }
    public void setHomeTeam(Squadra homeTeam) {
        this.homeTeam = homeTeam;
    }
    public Arbitro getArbitro() {
        return arbitro;
    }
    public void setArbitro(Arbitro arbitro) {
        this.arbitro = arbitro;
    }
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
        Partita other = (Partita) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }
}
