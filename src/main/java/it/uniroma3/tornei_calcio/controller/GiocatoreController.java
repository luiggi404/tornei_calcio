package it.uniroma3.tornei_calcio.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import it.uniroma3.tornei_calcio.model.Giocatore;
import it.uniroma3.tornei_calcio.model.Squadra;
import it.uniroma3.tornei_calcio.service.GiocatoreService;
import it.uniroma3.tornei_calcio.service.SquadraService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
public class GiocatoreController {
    private final GiocatoreService giocatoreService;
    private final SquadraService squadraService;

    public GiocatoreController(GiocatoreService giocatoreService,SquadraService squadraService) {
        this.giocatoreService = giocatoreService;
        this.squadraService = squadraService;
    }
    @GetMapping("/giocatori/{id}")
    public String show(@PathVariable Long id,Model model) {
        Optional<Giocatore> giocatore = giocatoreService.findById(id);
        if(!giocatore.isEmpty()){
            model.addAttribute("giocatore", giocatore.get());
            return "giocatori/show";
        }
        else{
            return "redirect:/giocatori";
        }
    }

    @GetMapping("/giocatori")
    public String list(Model model) {
        model.addAttribute("giocatori",giocatoreService.findAll());
        return "giocatori/list";
    }

    @GetMapping("/admin/giocatori/new")
    public String creaGiocatore(Model model) {
        Giocatore giocatore = new Giocatore();
        model.addAttribute("giocatore",giocatore);
        model.addAttribute("squadre",squadraService.findAll());
        return "admin/giocatori/form";
    }

    @PostMapping("/admin/giocatori/save")
    public String save(@Valid @ModelAttribute Giocatore giocatore, BindingResult bindingResult,Model model,
        @RequestParam(required = false) Long squadraId
    ) {
        if(squadraId!=null){
           squadraService.findById(squadraId).ifPresent(giocatore::setSquadra);
        }
        if(bindingResult.hasErrors()){
            model.addAttribute("squadre",squadraService.findAll());
            return "admin/giocatori/form";
        }
        giocatoreService.save(giocatore);
        return "redirect:/giocatori";
    }

    @GetMapping("/admin/giocatori/{id}/modifica")
    public String modificaGiocatore(@PathVariable Long id,Model model) {
        Optional<Giocatore> optional = giocatoreService.findById(id);
        if(!optional.isEmpty()){
            model.addAttribute("giocatore",optional.get());
            model.addAttribute("squadre",squadraService.findAll());
            return "admin/giocatori/form";
        }
        else{
            return"redirect:/giocatori" ;
        }
    }
    
    
}
