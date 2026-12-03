package hu.unideb.inf.bootstrap_cs10.controller;

import hu.unideb.inf.bootstrap_cs10.model.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    @GetMapping("/")
    String showHomepage(){
        return "index";
    }

    @Autowired
    PersonRepository personRepository;

    @GetMapping("/persons")
    String kjbcPIUHVKJBC(Model model){
        model.addAttribute("personsList", personRepository.findAll());
        return "persons";
    }
}
