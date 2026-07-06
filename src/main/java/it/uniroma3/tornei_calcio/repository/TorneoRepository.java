package it.uniroma3.tornei_calcio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import it.uniroma3.tornei_calcio.model.Partita;
import it.uniroma3.tornei_calcio.model.Stato;
import it.uniroma3.tornei_calcio.model.Torneo;

public interface TorneoRepository extends JpaRepository<Torneo,Long> {

	@Query("SELECT DISTINCT t FROM Torneo t LEFT JOIN FETCH t.squadre")
	List<Torneo> findAllWithSquadre();

	@Query("select p from Torneo t join t.partite p where t.id = :torneoId and p.stato = :stato")
	List<Partita> findPartiteByIdAndStato(@Param("torneoId") Long torneoId, @Param("stato") Stato stato);
}
