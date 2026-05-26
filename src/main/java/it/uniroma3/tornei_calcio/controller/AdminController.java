package it.uniroma3.tornei_calcio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import it.uniroma3.tornei_calcio.model.Torneo;
import it.uniroma3.tornei_calcio.service.PartitaService;
import it.uniroma3.tornei_calcio.service.SquadraService;
import it.uniroma3.tornei_calcio.service.TorneoService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
@RequestMapping("/admin")
public class AdminController {
    private final TorneoService torneoService;
    private final SquadraService squadraService;
    private final PartitaService partitaService;
    
    public AdminController(TorneoService torneoService, SquadraService squadraService, PartitaService partitaService) {
        this.torneoService = torneoService;
        this.squadraService = squadraService;
        this.partitaService = partitaService;
    }

    @GetMapping("tornei/nuovo")
    public String getCreazioneTorneo(Model model) {
        model.addAttribute("torneo", new Torneo());
        return "admin/formTorneo";
    }

    @PostMapping("tornei/nuovo")
    public String postSalvaTorneo(@ModelAttribute Torneo torneo) {
        torneoService.save(torneo);
        return "redirect:/admin/tornei";
    }
    
    @GetMapping("tornei/{id}/modifica")
    public String getModificaTorneo(@PathVariable Long idTorneo,Model model){
        model.addAttribute("torneo", torneoService.findById(idTorneo).get());
        return "/admin/formTorneo";
    }

    @PostMapping("tornei/{id}/modifica")
    public String postModificaTorneo(@PathVariable Long id, @ModelAttribute Torneo t) {
        t.setId(id);
        torneoService.save(t);
        return "redirect:/admin/tornei";
    }
}
