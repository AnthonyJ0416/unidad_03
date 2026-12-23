package ec.edu.uce.avanzada.infraestructure.persist.repository;

import ec.edu.uce.avanzada.domain.model.Cuenta;
import ec.edu.uce.avanzada.domain.repository.CuentaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaRepositoryImpl implements CuentaRepository {
    @Inject
    EntityManager entityManager;

    @Override
    public Cuenta buscarPorId(Integer id) {
        Cuenta p = this.entityManager.find(Cuenta.class, id);
        return p;
    }

   @Override
public void eliminar(Integer id) {
    Cuenta p = buscarPorId(id);
    if (p != null) {
        this.entityManager.remove(p);
    }
}

    @Override
    public void actualizar(Cuenta persona) {
        this.entityManager.merge(persona);
    }

    @Override
    public void insertar(Cuenta persona) {
        this.entityManager.persist(persona);
    }

}
