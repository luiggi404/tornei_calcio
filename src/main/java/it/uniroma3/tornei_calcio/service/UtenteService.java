package it.uniroma3.tornei_calcio.service;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.tornei_calcio.model.Utente;
import it.uniroma3.tornei_calcio.repository.UtenteRepository;

@Service
@Transactional(readOnly = true)
public class UtenteService {
    private UtenteRepository utenteRepository;

    public UtenteService(UtenteRepository utenteRepository) {
        this.utenteRepository = utenteRepository;
    }
    public Utente findByUsername(String username){
        Utente utente = utenteRepository.findByUsername(username);
        return utente;
    }
    
}
