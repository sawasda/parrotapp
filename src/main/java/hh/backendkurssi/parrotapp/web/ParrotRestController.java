package hh.backendkurssi.parrotapp.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hh.backendkurssi.parrotapp.repository.ParrotRepository;
import hh.backendkurssi.parrotapp.domain.Parrot;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/parrots")
public class ParrotRestController {

    private ParrotRepository parrotRepository;

    public ParrotRestController(ParrotRepository parrotRepository) {
        this.parrotRepository = parrotRepository;
    }

    @GetMapping
    public Iterable<Parrot> getAllParrots() {
        return parrotRepository.findAll();
    }

    @GetMapping("/{id}")
    public Parrot getParrotById(@PathVariable Long id) {
        return parrotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parrot not found"));
    }

}
