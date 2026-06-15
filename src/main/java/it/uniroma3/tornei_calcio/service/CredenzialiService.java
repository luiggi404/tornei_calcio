package it.uniroma3.tornei_calcio.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.tornei_calcio.model.Credenziali;
import it.uniroma3.tornei_calcio.repository.CredenzialiRepository;

@Service
@Transactional(readOnly = true)
public class CredenzialiService {
    private final PasswordEncoder passwordEncoder;
    private final CredenzialiRepository credenzialiRepository;

    public CredenzialiService(PasswordEncoder passwordEncoder, CredenzialiRepository credenzialiRepo) {
        this.passwordEncoder = passwordEncoder;
        this.credenzialiRepository = credenzialiRepo;
    }
    public Credenziali getCredenziali(Long id){
        Optional<Credenziali> credenziali = this.credenzialiRepository.findById(id);
        return credenziali.orElse(null);
    }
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
