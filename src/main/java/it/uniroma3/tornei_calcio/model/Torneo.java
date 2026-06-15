package it.uniroma3.tornei_calcio.model;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;

@Entity
public class Torneo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @DateTimeFormat(iso=DateTimeFormat.ISO.DATE)
    @Column(nullable = false)
    @NotNull(message = "La data del torneo è obbligatoria")
    private LocalDate anno;
    private String descrizione;
    @ManyToMany(fetch = FetchType.EAGER)
    private List<Squadra> squadre;
    @OneToMany(mappedBy = "torneo")
    private List<Partita> partite;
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
        Torneo other = (Torneo) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }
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
    public LocalDate getAnno() {
        return anno;
    }
    public void setAnno(LocalDate anno) {
        this.anno = anno;
    }
    public String getDescrizione() {
        return descrizione;
    }
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }
    public List<Squadra> getSquadre() {
        return squadre;
    }
    public void setSquadre(List<Squadra> squadre) {
        this.squadre = squadre;
    }
    public List<Partita> getPartite() {
        return partite;
    }
    public void setPartite(List<Partita> partite) {
        this.partite = partite;
    }
    
}
