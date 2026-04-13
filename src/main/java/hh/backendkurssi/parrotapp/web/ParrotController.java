package hh.backendkurssi.parrotapp.web;

import hh.backendkurssi.parrotapp.repository.TypeRepository;
import org.springframework.stereotype.Controller;

import hh.backendkurssi.parrotapp.domain.Parrot;
import hh.backendkurssi.parrotapp.repository.ParrotRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller

public class ParrotController {

    private final TypeRepository typeRepository;
    private final ParrotRepository parrotRepository;

    public ParrotController(ParrotRepository parrotRepository, TypeRepository typeRepository) {
        this.parrotRepository = parrotRepository;
        this.typeRepository = typeRepository;
    }

    @GetMapping("/parrots")
    public String getParrots(Model model) {
        model.addAttribute("parrots", parrotRepository.findAll());
        return "parrots";
    }

    @GetMapping("/addparrot")
    public String addParrot(Model model) {
        model.addAttribute("parrot", new Parrot());
        model.addAttribute("types", typeRepository.findAll());
        return "addparrot";
    }

    @PostMapping("/save")
    public String saveParrot(Parrot parrot) {
        parrotRepository.save(parrot);
        return "redirect:/parrots";
    }

    @GetMapping("/delete/{id}")
    public String deleteParrot(@PathVariable Long id) {
        parrotRepository.deleteById(id);
        return "redirect:/parrots";
    }

    @GetMapping("/edit/{id}")
    public String editParrot(@PathVariable Long id, Model model) {
        model.addAttribute("parrot", parrotRepository.findById(id));
        model.addAttribute("types", typeRepository.findAll());
        return "editparrot";
    }

}
