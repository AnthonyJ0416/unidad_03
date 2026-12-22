package ec.edu.uce.avanzada.infraestructure.persist.repository;

import javax.swing.text.html.parser.Entity;

import ec.edu.uce.avanzada.domain.model.Persona;
import ec.edu.uce.avanzada.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaRepositoryImpl implements PersonaRepository {
    @Inject
    EntityManager entityManager;

    @Override
    public Persona buscarPorId(Integer id) {
        Persona p = this.entityManager.find(Persona.class, id);
        return p;
    }

   @Override
public void eliminar(Integer id) {
    Persona p = buscarPorId(id);
    if (p != null) {
        this.entityManager.remove(p);
    }
}

    @Override
    public void actualizar(Persona persona) {
        this.entityManager.merge(persona);
    }

    @Override
    public void insertar(Persona persona) {
        this.entityManager.persist(persona);
    }

}
