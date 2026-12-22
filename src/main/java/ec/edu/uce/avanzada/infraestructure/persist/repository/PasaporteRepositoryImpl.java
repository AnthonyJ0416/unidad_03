package ec.edu.uce.avanzada.infraestructure.persist.repository;

import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.repository.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
@ApplicationScoped
@Transactional
public class PasaporteRepositoryImpl implements PasaporteRepository {
    @Inject
    EntityManager entityManager;

    @Override
    public Pasaporte buscarPorId(Integer id) {
        Pasaporte p = this.entityManager.find(Pasaporte.class, id);
        return p;
    }

    @Override
    public void eliminar(Integer id) {
        Pasaporte p = buscarPorId(id);
        this.entityManager.remove(p);
    }

    @Override
    public void actualizar(Pasaporte pasaporte) {
        this.entityManager.merge(pasaporte);
    }

    @Override
    public void insertar(Pasaporte pasaporte) {
        this.entityManager.persist(pasaporte);
    }

}