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

@Entity
public class Torneo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private LocalDate anno;
    private String descrizione;
    @ManyToMany
    private List<Squadra> squadre;
    @OneToMany(mappedBy = "torneo")
    private List<Partita> partite;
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
