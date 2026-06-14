package it.uniroma3.tornei_calcio.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;

import it.uniroma3.tornei_calcio.model.Squadra;
import it.uniroma3.tornei_calcio.service.SquadraService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
@RequestMapping("/squadre")
public class SquadraController {
    private SquadraService squadraService;
    public SquadraController(SquadraService squadraService) {
        this.squadraService=squadraService;
    }

    @GetMapping("/{id}")
    public String getDettagliSquadra(@PathVariable Long id,Model model) {
        Optional<Squadra> s = squadraService.findById(id);
        model.addAttribute("squadra",s.get());

        return "squadre/show";
    }
    @GetMapping("/list")
    public String getTutteSquadre(Model model) {
        model.addAttribute("squadre",squadraService.findAll());
        return "squadre/list";
    }
    
    @GetMapping("/admin/new")
    public String creazioneSquadra(Model model) {
        Squadra squadra = new Squadra();
        model.addAttribute("squadra",squadra);
        return "admin/squadre/form";
    }
    @PostMapping("/admin/new")
    public String save(@Valid @ModelAttribute Squadra squadra, BindingResult bindingResult,Model model) {
        
        if(!bindingResult.hasErrors()){
            squadraService.save(squadra);
            return "redirect:/squadre";
        }
        else{
            return "admin/squadre/form";
        }
    }
    @GetMapping("/admin/{id}/modifica")
    public String modificaSquadra(@PathVariable Long id,Model model) {
        Optional<Squadra> optional = squadraService.findById(id);
        if(!optional.isEmpty()){
            Squadra squadra = optional.get();
            model.addAttribute("squadra",squadra);
            return "admin/squadre/form";
        }
        else{
            return "redirect:/squadre";
        }
    }
    @PostMapping("/admin/{id}/delete")
    public String delete(@PathVariable Long id, Model model) {
        Optional<Squadra> opt = squadraService.findById(id);
        if (opt.isPresent()) {
            Squadra squadra = opt.get();

            boolean haPartite = !squadra.getHomePartite().isEmpty() || !squadra.getAwayPartite().isEmpty();
            boolean haTornei = !squadra.getTornei().isEmpty();
            boolean haGiocatori = !squadra.getGiocatori().isEmpty();

            if (haPartite || haTornei || haGiocatori) {
                model.addAttribute("errore", "Impossibile eliminare la squadra: ha partite, tornei o giocatori associati");
                model.addAttribute("squadre", squadraService.findAll());
                return "squadre/list";
            }

            squadraService.delete(squadra);
        }
        return "redirect:/squadre";
    }
    
}
