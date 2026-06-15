package it.uniroma3.tornei_calcio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.tornei_calcio.model.Squadra;
import it.uniroma3.tornei_calcio.repository.SquadraRepository;

@Service
@Transactional(readOnly = true)
public class SquadraService {
    private SquadraRepository squadraRepository;
    public SquadraService(SquadraRepository squadraRepository){
        this.squadraRepository = squadraRepository;
    }
    public Optional<Squadra> findById(Long id){
        return this.squadraRepository.findById(id);
    }
    public List<Squadra> findAll(){
        return this.squadraRepository.findAll();
    }
    @Transactional
    public void save(Squadra squadra){
        squadraRepository.save(squadra);
    }
    @Transactional
    public void delete(Squadra squadra){
        squadraRepository.delete(squadra);
    }
    
}
