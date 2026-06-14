package it.uniroma3.tornei_calcio.controller;

import it.uniroma3.tornei_calcio.service.SquadraService;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import it.uniroma3.tornei_calcio.model.Squadra;
import it.uniroma3.tornei_calcio.model.Torneo;
import it.uniroma3.tornei_calcio.service.TorneoService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
@RequestMapping("/tornei")
public class TorneoController {
    private final SquadraService squadraService;
    private final TorneoService torneoService;
    public TorneoController(TorneoService torneoService, SquadraService squadraService) {
        this.torneoService = torneoService;
        this.squadraService = squadraService;
    }
    @GetMapping
    public String list(Model model){
        model.addAttribute("tornei", torneoService.findAll());
        return "tornei/list";
    }

    @GetMapping("/{id}")
    public String show (@PathVariable Long id, Model model){
        Optional<Torneo> optional = torneoService.findById(id);
        if(optional.isPresent()){
            Torneo t = optional.get();
            model.addAttribute( "torneo", t);
        }
        else{
            return "redirect:/tornei";
        }
        return "tornei/show";
    }

    @GetMapping("{id}/classifica")
    public String classifica(@PathVariable Long id, Model model) {

        model.addAttribute("torneo", torneoService.findById(id).orElse(null));
        model.addAttribute("classifica",torneoService.getClassifica(id));
        return "tornei/classifica";
    }

    @GetMapping("/{id}/calendario")
    public String getCalendario(@PathVariable Long id, Model model) {
        Optional<Torneo> t = torneoService.findById(id);
        model.addAttribute("partite",torneoService.getPartiteProgrammate(id));
        model.addAttribute("torneo",t.get());
        return "tornei/calendario";
    }

    @GetMapping("/admin/tornei/new")
    public String createForm(Model model) {
        Torneo torneo = new Torneo();
        torneo.setSquadre(new ArrayList<>());
        model.addAttribute("torneo",torneo);
        model.addAttribute("squadre",squadraService.findAll());
        return "admin/tornei/form";
    }

    @PostMapping("/admin/tornei")
    public String save(@Valid @ModelAttribute Torneo torneo,
        BindingResult bindingResult, Model model,
        @RequestParam(required = false)String action,
        @RequestParam(required = false)Long squadraId,
        @RequestParam(required = false)List<Long> squadraIds) {
        //TODO: process POST request
        
        List<Squadra> squadre = new ArrayList<>();
        if(squadraIds != null){
            for(Long id : squadraIds){
                squadraService.findById(id).ifPresent(squadre::add);
            }
        }
        torneo.setSquadre(squadre);
        if("aggiungiSquadra".equals(action)){
            if (squadraId != null) {
                squadraService.findById(squadraId).ifPresent(s -> {
                    if (!torneo.getSquadre().contains(s)) {
                        torneo.getSquadre().add(s);
                    }
                });
            } else {
                model.addAttribute("errore", "Seleziona una squadra prima di aggiungerla");
            }
            model.addAttribute("squadre",squadraService.findAll());
            return "admin/tornei/form";
        }
        if(bindingResult.hasErrors()){
            model.addAttribute("squadre",squadraService.findAll());
            return "admin/tornei/form";
        }
        torneoService.save(torneo);
        

        return "redirect:/tornei";
    }
    @GetMapping("/admin/tornei/{id}/modifica")
    public String ModificaTorneo(@PathVariable Long id, Model model) {
        Optional<Torneo> optional = torneoService.findById(id);
        if(optional.isEmpty()){
            return "redirect:/tornei";
        }
        Torneo torneo = optional.get();
        if(torneo.getSquadre() == null) torneo.setSquadre(new ArrayList<>());
        model.addAttribute("torneo",torneo);
        model.addAttribute("squadre",squadraService.findAll());
        return "admin/tornei/form";
    }
    
    
    
}
