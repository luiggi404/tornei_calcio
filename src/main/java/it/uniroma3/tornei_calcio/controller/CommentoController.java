package it.uniroma3.tornei_calcio.controller;

import java.util.List;
import java.util.Optional;

// IMPORT CORRETTI PER LA SICUREZZA DI SPRING
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import it.uniroma3.tornei_calcio.model.Commento;
import it.uniroma3.tornei_calcio.model.Partita;
import it.uniroma3.tornei_calcio.model.Utente;
import it.uniroma3.tornei_calcio.service.CommentoService;
import it.uniroma3.tornei_calcio.service.PartitaService;
import it.uniroma3.tornei_calcio.service.UtenteService;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
@RequestMapping("/commenti")
public class CommentoController {

    private final CommentoService commentoService;
    private final UtenteService utenteService;
    private final PartitaService partitaService;

    // Costruttore per Dependency Injection
    public CommentoController(CommentoService commentoService, UtenteService utenteService, PartitaService partitaService) {
        this.commentoService = commentoService;
        this.utenteService = utenteService;
        this.partitaService = partitaService;
    }

    // Corretto {id} in {partitaId} per allinearlo con la @PathVariable
    @GetMapping("/partite/{partitaId}")
    public String getCommenti(@PathVariable Long partitaId, Model model) {
        Optional<Partita> partitaOptional = partitaService.findById(partitaId);
        
        if (partitaOptional.isPresent()) {
            // Passiamo l'oggetto reale a Thymeleaf con un nome esplicito stringa
            model.addAttribute("partita", partitaOptional.get());
            
            List<Commento> commenti = commentoService.findByPartitaId(partitaId);
            model.addAttribute("commenti", commenti);
            
            return "partite/commenti";
        }
        
        return "redirect:/tornei"; // Se la partita non esiste, evita il crash e reindirizza
    }

    @PostMapping("/partite/{idPartita}/nuovo")
    public String postAggiungiCommento(@PathVariable Long idPartita,
                                       @RequestParam String commentoUtente,
                                       Authentication authentication) {
            
            String username = authentication.getName();
            Utente utente = utenteService.findByUsername(username);
            
            Optional<Partita> partitaOptional = partitaService.findById(idPartita);
            
            if (partitaOptional.isPresent()) {
                Commento commento = new Commento();
                commento.setTesto(commentoUtente);
                commento.setUtente(utente);

                commento.setPartita(partitaOptional.get()); 
                commentoService.saveCommento(commento); 
                
                return "redirect:/commenti/partite/" + idPartita;
            }
            
            return "redirect:/tornei";
    }
    //modifica commento
    @PostMapping("/partite/{commentoId}/modifica")
    public String postModificaCommento(@PathVariable Long commentoId,
        @RequestParam String modificaCommento,Authentication authentication) {
            String nomeUtente = authentication.getName();
            Utente utente = utenteService.findByUsername(nomeUtente);
            //TODO: process POST request
            Optional<Commento> commento = commentoService.CommentofindById(commentoId);
            if(commento.isPresent() && commento.get().getUtente()==utente){
                Commento commentoModificato = commento.get();
                commentoModificato.setTesto(modificaCommento);
                commentoService.saveCommento(commentoModificato);
                Long partitaId = commentoModificato.getPartita().getId();
                return "redirect:/commenti/partite" + partitaId;
            }
            else{
                return "redirect:/commenti/";
            }
    }
    
}