package it.uniroma3.tornei_calcio.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Arbitro {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private String cognome;
    @Column(nullable = false, unique = true)
    private Integer codiceArbitrariale; 
    @OneToMany(mappedBy = "arbitro")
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
    public String getCognome() {
        return cognome;
    }
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }
    public Integer getCodiceArbitrariale() {
        return codiceArbitrariale;
    }
    public void setCodiceArbitrariale(Integer codiceArbitrariale) {
        this.codiceArbitrariale = codiceArbitrariale;
    }
    public List<Partita> getPartite() {
        return partite;
    }
    public void setPartite(List<Partita> partite) {
        this.partite = partite;
    }
}
