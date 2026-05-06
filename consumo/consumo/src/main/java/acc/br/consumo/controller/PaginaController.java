package acc.br.consumo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import acc.br.consumo.model.Endereco;
import acc.br.consumo.repository.EnderecoRepository;

@Controller
public class PaginaController {

    @Autowired
    private EnderecoRepository repository;

    // abre a página
    @GetMapping("/")
    public String pagina(Model model) {
        model.addAttribute("endereco", new Endereco());
        model.addAttribute("lista", repository.findAll());
        return "index";
    }

    // salva no banco
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Endereco endereco) {
        repository.save(endereco);
        return "redirect:/";
    }
}