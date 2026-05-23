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
        return "torneo/show";
    }
}
