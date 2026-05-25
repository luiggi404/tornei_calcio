package it.uniroma3.tornei_calcio.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import it.uniroma3.tornei_calcio.model.Torneo;
import it.uniroma3.tornei_calcio.service.TorneoService;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/tornei")
public class TorneoController {
    private final TorneoService torneoService;
    public TorneoController(TorneoService torneoService) {
        this.torneoService = torneoService;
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
    
    
}
