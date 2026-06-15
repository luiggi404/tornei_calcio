package it.uniroma3.tornei_calcio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.tornei_calcio.model.Giocatore;
import it.uniroma3.tornei_calcio.repository.GiocatoreRepository;

@Service
@Transactional(readOnly = true)
public class GiocatoreService {
    private final GiocatoreRepository giocatoreRepository;
    public GiocatoreService(GiocatoreRepository giocatoreRepository){
        this.giocatoreRepository = giocatoreRepository;
    }
    public Optional<Giocatore> findById(Long id){
        return giocatoreRepository.findById(id);
    }

    public List<Giocatore> findAll(){
        return giocatoreRepository.findAll();
    }
    @Transactional
    public void save(Giocatore giocatore){
        giocatoreRepository.save(giocatore);
    }
}
