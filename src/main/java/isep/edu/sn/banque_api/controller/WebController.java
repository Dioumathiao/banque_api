package isep.edu.sn.banque_api.controller;

import isep.edu.sn.banque_api.entity.Compte;
import isep.edu.sn.banque_api.repository.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class WebController {

    private final CompteRepository compteRepository;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/comptes")
    public String comptes(Model model) {
        model.addAttribute("comptes", compteRepository.findAll());
        model.addAttribute("compte", new Compte());
        return "comptes";
    }

    @PostMapping("/comptes/save")
    public String save(@ModelAttribute Compte compte) {
        compteRepository.save(compte);
        return "redirect:/comptes";
    }

    @GetMapping("/comptes/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Compte compte = compteRepository.findById(id).orElseThrow();
        model.addAttribute("compte", compte);
        return "modifier";
    }

    @PostMapping("/comptes/update")
    public String update(@ModelAttribute Compte compte) {
        compteRepository.save(compte);
        return "redirect:/comptes";
    }

    @GetMapping("/comptes/delete/{id}")
    public String delete(@PathVariable Long id) {
        compteRepository.deleteById(id);
        return "redirect:/comptes";
    }
}
