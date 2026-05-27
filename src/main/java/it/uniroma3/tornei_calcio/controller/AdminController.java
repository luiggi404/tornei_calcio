package it.uniroma3.tornei_calcio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import it.uniroma3.tornei_calcio.model.Torneo;
import it.uniroma3.tornei_calcio.service.TorneoService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
@RequestMapping("/admin")
public class AdminController {
    private final TorneoService torneoService;
    
    public AdminController(TorneoService torneoService) {
        this.torneoService = torneoService;
    }

    @GetMapping("tornei/nuovo")
    public String getCreazioneTorneo(Model model) {
        model.addAttribute("torneo", new Torneo());
        model.addAttribute("actionUrl", "/admin/tornei/nuovo");
        return "admin/form";
    }

    @PostMapping("tornei/nuovo")
    public String postSalvaTorneo(@ModelAttribute Torneo torneo) {
        torneoService.save(torneo);
        return "redirect:/admin/tornei";
    }

    @GetMapping("/tornei")
    public String getTorneiAdmin(Model model) {
        model.addAttribute("tornei", torneoService.findAll());
        return "admin/tornei";
    }

    @GetMapping("/index")
    public String getIndex() {
        return "admin/index";
    }
    
    @GetMapping("tornei/{id}/modifica")
    public String getModificaTorneo(@PathVariable Long id, Model model){
        model.addAttribute("torneo", torneoService.findById(id).get());
        model.addAttribute("actionUrl", "/admin/tornei/" + id + "/modifica");
        return "admin/form";
    }

    @PostMapping("tornei/{id}/modifica")
    public String postModificaTorneo(@PathVariable("id") Long id, @ModelAttribute Torneo t) {
        t.setId(id);
        torneoService.save(t);
        return "redirect:/admin/tornei";
    }
}
