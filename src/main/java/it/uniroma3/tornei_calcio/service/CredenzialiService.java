package it.uniroma3.tornei_calcio.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import it.uniroma3.tornei_calcio.model.Credenziali;
import it.uniroma3.tornei_calcio.repository.CredenzialiRepository;
import jakarta.transaction.Transactional;

@Service
public class CredenzialiService {
    @Autowired
    private PasswordEncoder passwordEncoder;
    private CredenzialiRepository credenzialiRepository;

    public CredenzialiService(PasswordEncoder passwordEncoder, CredenzialiRepository credenzialiRepo) {
        this.passwordEncoder = passwordEncoder;
        this.credenzialiRepository = credenzialiRepo;
    }
    @Transactional
    public Credenziali getCredenziali(Long id){
        Optional<Credenziali> credenziali = this.credenzialiRepository.findById(id);
        return credenziali.orElse(null);
    }
    @Transactional
    public Credenziali getCredenziali(String username){
        Optional<Credenziali> credenziali = credenzialiRepository.findByUsername(username);
        return credenziali.orElse(null);
    }

    @Transactional
    public Credenziali saveCredenziali(Credenziali credenziali){
        credenziali.setRole(Credenziali.DEFAULT_ROLE);
        credenziali.setPassword(this.passwordEncoder.encode(credenziali.getPassword()));
        return this.credenzialiRepository.save(credenziali);
    }

    

}
