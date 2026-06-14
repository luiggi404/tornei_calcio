package it.uniroma3.tornei_calcio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import it.uniroma3.tornei_calcio.model.Partita;
import it.uniroma3.tornei_calcio.repository.PartitaRepository;

@Service
public class PartitaService {
    private final PartitaRepository partitaRepository;
    public PartitaService(PartitaRepository partitaRepository){
        this.partitaRepository = partitaRepository;
    }
    public Optional<Partita> findById(Long id){
        return partitaRepository.findById(id);
    }
    public List<Partita> findAll(){
        return partitaRepository.findAll();
    }
    public void save(Partita partita){
        partitaRepository.save(partita);
    }
    public void delete(Partita partita){
        partitaRepository.delete(partita);
    }
    
}
