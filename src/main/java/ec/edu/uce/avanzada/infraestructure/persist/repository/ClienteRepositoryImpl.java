package ec.edu.uce.avanzada.infraestructure.persist.repository;

import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public Cliente buscarPorId(Integer id) {
        return this.entityManager.find(Cliente.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Cliente cliente = buscarPorId(id);
        if (cliente != null) {
            this.entityManager.remove(cliente);
        }
    }

    @Override
    public void actualizar(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void insertar(Cliente cliente) {
        this.entityManager.persist(cliente);
    }
}