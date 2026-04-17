package ProyectoPrueba.Backend.controlador;

import ProyectoPrueba.Backend.entidad.Persona;
import ProyectoPrueba.Backend.repositorio.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class PersonaController {

    @Autowired
    private PersonaRepository repo;

    @GetMapping("/personas")
    public List<Persona> getPersonas() {
        return repo.findAll();
    }

    @PostMapping("/personas")
    public Persona guardar(@RequestBody Persona persona) {
        return repo.save(persona);
    }
}