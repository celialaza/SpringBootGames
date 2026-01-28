package org.example.helloworldspringboot2026;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
class WebController {
    GameRepository gameRepository;
    public WebController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

@GetMapping("/")
    public String index(Model model){
    model.addAttribute("games", gameRepository.findAll());
    System.out.println(gameRepository.getPlatforms());
    return "index";
    }

    @GetMapping("/{nombre}")
    public String saludo(@PathVariable String nombre, Model model){
    model.addAttribute("nombre", nombre);
    return "saludo";
    }

    @GetMapping("/games/{id}")
    public String juego(@PathVariable Integer id, Model model)
    {
        if(gameRepository.findById(id).isPresent()){
            model.addAttribute("juego", gameRepository.findById(id).get());
            return "juego";
        } else {
            model.addAttribute("descripcion", "no existe el juego con id " + id);
            return "error";
        }

    }
}
