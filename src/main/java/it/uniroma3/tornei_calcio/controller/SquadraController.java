package it.uniroma3.tornei_calcio.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import it.uniroma3.tornei_calcio.model.Squadra;
import it.uniroma3.tornei_calcio.service.SquadraService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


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
    
    
    
}
