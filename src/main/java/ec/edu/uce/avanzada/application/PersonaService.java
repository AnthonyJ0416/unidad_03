package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Persona;
import ec.edu.uce.avanzada.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaService {
    @Inject
    PersonaRepository personaRepository;

    public Persona buscarPorId(Integer id) {
        return personaRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.personaRepository.eliminar(id);
    }

    public void actualizar(Persona persona) {
        this.personaRepository.actualizar(persona);
    }

    public void insertar(Persona persona) {
        this.personaRepository.insertar(persona);
    }
}
