package it.uniroma3.tornei_calcio.controller;

import java.util.Optional;
import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import it.uniroma3.tornei_calcio.model.Arbitro;
import it.uniroma3.tornei_calcio.model.Partita;
import it.uniroma3.tornei_calcio.model.Stato;
import it.uniroma3.tornei_calcio.service.ArbitroService;
import it.uniroma3.tornei_calcio.service.CommentoService;
import it.uniroma3.tornei_calcio.service.PartitaService;
import it.uniroma3.tornei_calcio.service.SquadraService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;



@Controller
public class PartitaController {
    private final ArbitroService arbitroService;
    private final SquadraService squadraService;
    private final PartitaService partitaService;
    private final CommentoService commentoService;

    public PartitaController(ArbitroService arbitroService, SquadraService squadraService,
            PartitaService partitaService,CommentoService commentoService) {
        this.arbitroService = arbitroService;
        this.squadraService = squadraService;
        this.partitaService = partitaService;
        this.commentoService = commentoService;
    }

    @GetMapping("/partite")
    public String listaPartite(Model model) {
        model.addAttribute("partite",partitaService.findAll());
        return "partite/list";
    }
    
    @GetMapping("/{id}")
    public String show(@PathVariable Long id, Model model) {
        return new String();
    }

    @GetMapping("/admin/partite/new")
    public String createForm(Model model) {
        Partita partita = new Partita();
        partita.setStato(Stato.SCHEDULED);
        model.addAttribute("partita",partita);
        model.addAttribute("squadre",squadraService.findAll());
        model.addAttribute("arbitri",arbitroService.findAll());      
        return "admin/partite/form";
    }
    @PostMapping("/admin/partite/save")
    public String save(@Valid @ModelAttribute Partita partita,BindingResult bindingResult, Model model,
        @RequestParam(required = false) Long homeTeamId,@RequestParam(required = false) Long awayTeamId,
        @RequestParam(required = false) Long arbitroId
    ) {
        if (partita.getId() == null) {
            partita.setStato(Stato.SCHEDULED);
        } else if (partita.getStato() == null) {
            partita.setStato(Stato.SCHEDULED);
        }

        if (partita.getId() == null && partita.getDataEora() != null && !partita.getDataEora().isAfter(LocalDateTime.now())) {
            bindingResult.rejectValue("dataEora", "future", "La data e ora della partita devono essere future");
        }

        if(homeTeamId!=null && awayTeamId!=null && arbitroId!=null){
            squadraService.findById(homeTeamId).ifPresent(s->partita.setHomeTeam(s));
            squadraService.findById(awayTeamId).ifPresent(s->partita.setAwayTeam(s));
            arbitroService.findById(arbitroId).ifPresent(a->partita.setArbitro(a));
        }
        if(bindingResult.hasErrors()){
            model.addAttribute("squadre",squadraService.findAll());
            model.addAttribute("arbitri",arbitroService.findAll());
            return "admin/partite/form";
        }

        partitaService.save(partita);
        
        return "redirect:/partite";
    }

    @GetMapping("/admin/partite/{id}/modifica")
    public String modificaPartita(@PathVariable Long id,Model model) {
        Optional<Partita> opt = partitaService.findById(id);
        if(!opt.isEmpty()){
            model.addAttribute("partita",opt.get());
            model.addAttribute("squadre",squadraService.findAll());
            model.addAttribute("arbitri",arbitroService.findAll());
            return "admin/partite/form";
        }
        return "redirect:/partite";
    }

    @GetMapping("/admin/partite/{id}/risultato")
    public String formRisultato(@PathVariable Long id,Model model) {
        Optional<Partita> opt = partitaService.findById(id);
        if(!opt.isEmpty()){
            model.addAttribute("partita",opt.get());
            return "admin/partite/formRisultato";
        }
        return "redirect:/partite";
    }
    @PostMapping("/admin/partite/{id}/risultato")
    public String saveRisultato(@PathVariable Long id,@RequestParam Integer goalsHome,
        @RequestParam Integer goalsAway) {
        Optional<Partita> opt = partitaService.findById(id);
        if(!opt.isEmpty()){
            Partita partita = opt.get();
            partita.setGoalsHome(goalsHome);
            partita.setGoalsAway(goalsAway);
            partita.setStato(Stato.PLAYED);
            partitaService.save(partita);
        }
        return "redirect:/partite";
    }
   @PostMapping("/admin/partite/{id}/delete")
    public String delete(@PathVariable Long id) {
        Optional<Partita> opt = partitaService.findById(id);
        if (opt.isPresent()) {
            Partita partita = opt.get();
            commentoService.deleteAll(commentoService.findByPartita(partita));
            partitaService.delete(partita);
        }
        return "redirect:/partite";
    }
        
    
    
    
}
