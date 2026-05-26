package it.uniroma3.tornei_calcio.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import it.uniroma3.tornei_calcio.model.Partita;
import it.uniroma3.tornei_calcio.model.RigaClassifica;
import it.uniroma3.tornei_calcio.model.Squadra;
import it.uniroma3.tornei_calcio.model.Stato;
import it.uniroma3.tornei_calcio.model.Torneo;
import it.uniroma3.tornei_calcio.repository.TorneoRepository;

@Service
public class TorneoService {
    private final TorneoRepository torneoRepository;

    public TorneoService(TorneoRepository torneoRepository){
        this.torneoRepository = torneoRepository;
    }
    public Optional<Torneo> findById(Long id){
        return this.torneoRepository.findById(id);
    }
    public List<Torneo> findAll(){
        return this.torneoRepository.findAll();
    }

    public List<RigaClassifica> getClassifica(Long torneoId) {
    Torneo torneo = torneoRepository.findById(torneoId).get();
    Map<Long, RigaClassifica> mappa = new LinkedHashMap<>();

    for (Squadra s : torneo.getSquadre()) {
        mappa.put(s.getId(), new RigaClassifica(s));
    }

    for (Partita p : torneo.getPartite()) {
        if (p.getStato() == Stato.PLAYED) {
            mappa.get(p.getHomeTeam().getId()).aggiungiRisultato(p.getGoalsHome(), p.getGoalsAway());
            mappa.get(p.getAwayTeam().getId()).aggiungiRisultato(p.getGoalsAway(), p.getGoalsHome());
        }
    }

    List<RigaClassifica> classifica = new ArrayList<>(mappa.values());

    for (int i = 0; i < classifica.size() - 1; i++) {
        for (int j = i + 1; j < classifica.size(); j++) {
            if (classifica.get(j).getPunti() > classifica.get(i).getPunti()) {
                RigaClassifica temp = classifica.get(i);
                classifica.set(i, classifica.get(j));
                classifica.set(j, temp);
            }
        }
    }

    return classifica;
    }

    public List<Partita> getPartiteProgrammate (Long id){
        return torneoRepository.findPartiteByIdAndStato(id, Stato.SCHEDULED);
    }

    public Torneo save(Torneo torneo) {
    return torneoRepository.save(torneo);
}
}
