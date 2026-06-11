package it.uniroma3.tornei_calcio.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import it.uniroma3.tornei_calcio.model.Arbitro;
import it.uniroma3.tornei_calcio.service.ArbitroService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
public class ArbitroController {
    private final ArbitroService arbitroService;

    public ArbitroController(ArbitroService arbitroService) {
        this.arbitroService = arbitroService;
    }

    
    @GetMapping("/arbitri")
    public String list(Model model) {
        model.addAttribute("arbitri",arbitroService.findAll());
        return "arbitri/list";        
    }
    
    @GetMapping("/admin/arbitri/new")
    public String form(Model model) {
        Arbitro arbitro = new Arbitro();
        model.addAttribute("arbitro",arbitro);
        return "admin/arbitri/form";
    }

    @PostMapping("/admin/arbitri/save")
    public String saveArbitro(@Valid @ModelAttribute Arbitro arbitro,BindingResult bindingResult) {
        if(!bindingResult.hasErrors()){
            arbitroService.save(arbitro);
        }
        return "redirect:/arbitri";
    }
    @GetMapping("/admin/arbitri/{id}/modifica")
    public String modificaArbitro(@PathVariable Long id,Model model) {
        Optional<Arbitro> opt = arbitroService.findById(id);
        if(!opt.isEmpty()){
            Arbitro arbitro = opt.get();
            model.addAttribute("arbitro",arbitro);
            return "admin/arbitri/form";
        }
        return "redirect:/arbitri";
    }
    
    
    
}
