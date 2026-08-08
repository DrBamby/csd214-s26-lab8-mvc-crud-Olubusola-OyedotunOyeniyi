package app.controllers;
import app.entities.PublicationEntity;
import app.repositories.PublicationEntityRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller @RequestMapping("/publications")
public class PublicationController {
    private final PublicationEntityRepository repo;
    public PublicationController(PublicationEntityRepository repo) { this.repo = repo; }
    @GetMapping public String list(Model model) { model.addAttribute("publications", repo.findAll()); return "publication-list"; }
    @GetMapping("/new") public String showForm(Model model) { model.addAttribute("publication", new PublicationEntity()); return "publication-form"; }
    @PostMapping("/save") public String save(@ModelAttribute("publication") PublicationEntity pub) { repo.save(pub); return "redirect:/publications"; }
    @GetMapping("/edit/{id}") public String edit(@PathVariable("id") Long id, Model model) { model.addAttribute("publication", repo.findById(id).orElseThrow()); return "publication-form"; }
    @GetMapping("/delete/{id}") public String delete(@PathVariable("id") Long id) { repo.deleteById(id); return "redirect:/publications"; }
}
