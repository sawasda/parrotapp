package hh.backendkurssi.parrotapp.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import hh.backendkurssi.parrotapp.repository.TypeRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller

public class TypeController {

    @Autowired
    private TypeRepository typeRepository;

    public TypeController(TypeRepository typeRepository) {
        this.typeRepository = typeRepository;
    }

    @GetMapping("/typelist")
    public String getTypeList(Model model) {
        model.addAttribute("types", typeRepository.findAll());
        return "typelist";
    }
    
}
