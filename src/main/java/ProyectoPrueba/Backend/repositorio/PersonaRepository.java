package ProyectoPrueba.Backend.repositorio;

import ProyectoPrueba.Backend.entidad.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<Persona, Long> {
}
