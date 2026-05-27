package it.uniroma3.tornei_calcio.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.uniroma3.tornei_calcio.model.Utente;

 public interface UtenteRepository extends JpaRepository<Utente,Long>{
    public Utente findByUsername(String username);
}
