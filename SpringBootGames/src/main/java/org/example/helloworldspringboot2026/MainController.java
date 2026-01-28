package org.example.helloworldspringboot2026;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;

import java.util.List;

@RestController
@RequestMapping("/api")
class MainController {
    @Autowired
    private GameRepository gameRepository;
    private final SpringResourceTemplateResolver springResourceTemplateResolver;

    MainController(SpringResourceTemplateResolver springResourceTemplateResolver) {
        this.springResourceTemplateResolver = springResourceTemplateResolver;
    }

    /*end-point*/
    @GetMapping("/")
    public List<String> index() {
        return List.of("Hello, World!", "DAM");
    }

    @GetMapping("/greet")
    public String greet() {
        return "Greetings from Spring Boot!";

    }

    @GetMapping("/saludar/{nombre}/{apellido}")
    public String saludarCompleto(@PathVariable String nombre, @PathVariable String apellido) {
        return "hello " + nombre + " " + apellido;
    }

    @GetMapping("/saludarJSON")
    public String saludarJSON(@RequestBody Persona data) {
        System.out.println(data);
        return "Jelou " + data.getNombre() + " " + data.getApellido();
    }

    @GetMapping("/test3")
    public Persona test3(@RequestBody Persona data) {
        Persona salida = new Persona();
        salida.setNombre(data.getNombre().toUpperCase());
        salida.setApellido(data.getApellido().toUpperCase());
        return salida;

    }

    @GetMapping("/test4")
    public Boolean test4(@RequestBody Persona data) {
        if (data.getNombre().isEmpty() || data.getApellido().isEmpty()) {
            return false;
        } else {
            return true;
        }

    }
    @GetMapping("/saludar3/{idioma}")
    public String saludar3(@PathVariable String idioma, @RequestParam String nombre) {
        switch(idioma) {
            case "es":
                return "Hola " + nombre ;
            case "en":
                return "Hello " + nombre ;
            case "fr":
                return "Bonjour " + nombre ;
            case "it":
                return "Ciao " + nombre ;
            case "de":
                return "Hallo " + nombre ;
        }
        return "Hello " + nombre ;
    }
    @GetMapping("/hola3")
    String hola3(@RequestBody Persona p){
        return "Hola "+p.getNombre();
    }
        @GetMapping("/games")
        public List<Game> findAll(){
        return gameRepository.findAll();
    }
    @GetMapping("/games/{id}")
    public ResponseEntity<Game> findById(@PathVariable int id){
        Game game = gameRepository.findById(id).orElse(null);
        return ResponseEntity.ok(game);
        //return game.map(Game g -> ResponseEntity.ok(g))
        // .orElse( ResponseEntity.notFound().build());
    }
    @PostMapping("/games")
    public Game save(@RequestBody Game game){
        return gameRepository.save(game);
    }



}

