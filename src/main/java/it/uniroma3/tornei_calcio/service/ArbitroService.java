package it.uniroma3.tornei_calcio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import it.uniroma3.tornei_calcio.model.Arbitro;
import it.uniroma3.tornei_calcio.repository.ArbitroRepository;

@Service
public class ArbitroService {
    private final ArbitroRepository arbitroRepository;
    public ArbitroService(ArbitroRepository arbitroRepository){
        this.arbitroRepository = arbitroRepository;
    }
    public Optional<Arbitro> findById(Long id){
        return arbitroRepository.findById(id);
    }
    public List<Arbitro> findAll(){
        return arbitroRepository.findAll();
    }
    public void save(Arbitro arbitro){
        arbitroRepository.save(arbitro);
    }
}
