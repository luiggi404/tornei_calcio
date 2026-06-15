package it.uniroma3.tornei_calcio.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import it.uniroma3.tornei_calcio.model.Partita;
import it.uniroma3.tornei_calcio.model.Stato;
import it.uniroma3.tornei_calcio.model.Torneo;

public interface TorneoRepository extends JpaRepository<Torneo,Long> {

	@Query("select p from Torneo t join t.partite p where t.id = :torneoId and p.stato = :stato")
	List<Partita> findPartiteByIdAndStato(@Param("torneoId") Long torneoId, @Param("stato") Stato stato);
}
