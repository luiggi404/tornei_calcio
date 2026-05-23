package it.uniroma3.tornei_calcio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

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
}
