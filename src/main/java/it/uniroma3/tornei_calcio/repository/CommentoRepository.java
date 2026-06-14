package it.uniroma3.tornei_calcio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.uniroma3.tornei_calcio.model.Commento;
import it.uniroma3.tornei_calcio.model.Partita;

@Repository
public interface CommentoRepository extends JpaRepository<Commento, Long> {
    public List<Commento> findByPartitaId(Long id);
    List<Commento> findByPartita(Partita partita);
}
