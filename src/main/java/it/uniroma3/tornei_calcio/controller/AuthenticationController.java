package it.uniroma3.tornei_calcio.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import it.uniroma3.tornei_calcio.model.Credenziali;
import it.uniroma3.tornei_calcio.model.Utente;
import it.uniroma3.tornei_calcio.service.CredenzialiService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
public class AuthenticationController {
    private final CredenzialiService credenzialiService;

    public AuthenticationController(CredenzialiService credenzialiService) {
        this.credenzialiService = credenzialiService;
    }
    @GetMapping("/register")
    public String registerForm(@PathVariable Long id, Model model) {
        model.addAttribute("user",new Utente());
        model.addAttribute("credenziali", new Credenziali());
        return "authentication/utenteRegistrato";
    }

    @GetMapping("/login")
    public String login(Model model) {
        return "authentication/login";
    }
    @GetMapping("/admin/index")
    public String index() {
        return "admin/index";
    }
    @PostMapping("/register")
    public String registraUtente(@Valid @ModelAttribute Utente utente,
         BindingResult bindingResultUtente, 
         @Valid @ModelAttribute Credenziali credenziali, BindingResult credenzialiBindingResult) {
        if(!bindingResultUtente.hasErrors() && !credenzialiBindingResult.hasErrors()){
            credenziali.setUtente(utente);
            credenzialiService.saveCredenziali(credenziali);
            return "redirect:/";
        }
        return "authentication/registraUtente";
    }
    
    
    
}
