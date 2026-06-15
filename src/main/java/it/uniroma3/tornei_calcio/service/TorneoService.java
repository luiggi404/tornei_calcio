package it.uniroma3.tornei_calcio.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.tornei_calcio.model.ClassificaDTO;
import it.uniroma3.tornei_calcio.model.Partita;
import it.uniroma3.tornei_calcio.model.RigaClassifica;
import it.uniroma3.tornei_calcio.model.Squadra;
import it.uniroma3.tornei_calcio.model.Stato;
import it.uniroma3.tornei_calcio.model.Torneo;
import it.uniroma3.tornei_calcio.repository.TorneoRepository;

@Service
@Transactional(readOnly = true)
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
    // 1. Caricamento semplice
    Torneo torneo = torneoRepository.findById(torneoId)
                                     .orElseThrow(() -> new RuntimeException("Torneo non trovato"));
    
    // 2. FORZIAMO il caricamento delle collezioni "aprendo" i dati mentre la transazione è attiva
    torneo.getSquadre().size(); 
    torneo.getPartite().size(); 

    Map<Long, RigaClassifica> mappa = new LinkedHashMap<>();

    for (Squadra s : torneo.getSquadre()) {
        mappa.put(s.getId(), new RigaClassifica(s));
    }

    for (Partita p : torneo.getPartite()) {
        if (p.getStato() == Stato.PLAYED) {
            if(mappa.containsKey(p.getHomeTeam().getId())) {
                mappa.get(p.getHomeTeam().getId()).aggiungiRisultato(p.getGoalsHome(), p.getGoalsAway());
            }
            if(mappa.containsKey(p.getAwayTeam().getId())) {
                mappa.get(p.getAwayTeam().getId()).aggiungiRisultato(p.getGoalsAway(), p.getGoalsHome());
            }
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

    @Transactional(readOnly = true)
    public List<ClassificaDTO> getClassificaDTO(Long torneoId) {
        Torneo torneo = torneoRepository.findById(torneoId)
                .orElseThrow(() -> new RuntimeException("Torneo non trovato"));
        
        // Forza il caricamento delle collezioni
        torneo.getSquadre().size();
        torneo.getPartite().size();

        // LOGICA DI CALCOLO INTEGRATA (Niente metodi mancanti!)
        Map<Long, RigaClassifica> mappa = new LinkedHashMap<>();
        for (Squadra s : torneo.getSquadre()) {
            mappa.put(s.getId(), new RigaClassifica(s));
        }

        for (Partita p : torneo.getPartite()) {
            if (p.getStato() == Stato.PLAYED) {
                if(mappa.containsKey(p.getHomeTeam().getId())) {
                    mappa.get(p.getHomeTeam().getId()).aggiungiRisultato(p.getGoalsHome(), p.getGoalsAway());
                }
                if(mappa.containsKey(p.getAwayTeam().getId())) {
                    mappa.get(p.getAwayTeam().getId()).aggiungiRisultato(p.getGoalsAway(), p.getGoalsHome());
                }
            }
        }

        List<RigaClassifica> classifica = new ArrayList<>(mappa.values());
        // Ordinamento per punti
        classifica.sort((r1, r2) -> Integer.compare(r2.getPunti(), r1.getPunti()));

        // CONVERSIONE IN DTO
        return classifica.stream()
            .map(e -> new ClassificaDTO(
                e.getSquadra().getNome(),
                e.getPunti(),
                e.getVittorie(),
                e.getPareggi(),
                e.getPerse(),
                e.getGoalFatti(),
                e.getGoalSubiti()
            )).toList();
    }

    public List<Partita> getPartiteProgrammate (Long id){
        return torneoRepository.findPartiteByIdAndStato(id, Stato.SCHEDULED);
    }

    @Transactional
    public Torneo save(Torneo torneo) {
        return torneoRepository.save(torneo);
    }
}
