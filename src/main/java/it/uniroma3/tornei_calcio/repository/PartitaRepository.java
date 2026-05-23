package it.uniroma3.tornei_calcio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.uniroma3.tornei_calcio.model.Partita;

public interface PartitaRepository extends JpaRepository<Partita, Long>{    
}
