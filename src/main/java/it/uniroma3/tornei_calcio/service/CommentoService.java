package it.uniroma3.tornei_calcio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import it.uniroma3.tornei_calcio.model.Commento;
import it.uniroma3.tornei_calcio.model.Partita;
import it.uniroma3.tornei_calcio.repository.CommentoRepository;
import jakarta.transaction.Transactional;

@Service
public class CommentoService {
    private CommentoRepository commentoRepository;

    public CommentoService(CommentoRepository commentoRepository) {
        this.commentoRepository = commentoRepository;
    }
    public Optional<Commento> CommentofindById(Long id){
        Optional<Commento> commento = commentoRepository.findById(id);
        return commento;
    }
    @Transactional
    public void saveCommento(Commento nuovoCommento){
        commentoRepository.save(nuovoCommento);
    }
    public List<Commento> findByPartitaId(Long id){
        List<Commento> commenti = commentoRepository.findByPartitaId(id);
        return commenti;
    }
    public List<Commento> findByPartita(Partita partita) {
        return commentoRepository.findByPartita(partita);
    }

    public void deleteAll(List<Commento> commenti) {
        commentoRepository.deleteAll(commenti);
    }

}
