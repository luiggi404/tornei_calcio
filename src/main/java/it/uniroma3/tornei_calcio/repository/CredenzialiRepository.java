package it.uniroma3.tornei_calcio.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.uniroma3.tornei_calcio.model.Credenziali;

public interface CredenzialiRepository extends JpaRepository<Credenziali,Long>{
    public Optional<Credenziali> findByUsername(String username);
}
