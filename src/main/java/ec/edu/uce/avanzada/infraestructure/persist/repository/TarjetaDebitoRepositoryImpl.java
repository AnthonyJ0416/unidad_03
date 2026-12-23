package ec.edu.uce.avanzada.infraestructure.persist.repository;

import ec.edu.uce.avanzada.domain.model.Cuenta;
import ec.edu.uce.avanzada.domain.model.TarjetaDebito;
import ec.edu.uce.avanzada.domain.repository.TarjetaDebitoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TarjetaDebitoRepositoryImpl implements TarjetaDebitoRepository {
    @Inject
    EntityManager entityManager;

    @Override
    public TarjetaDebito buscarPorId(Integer id) {
        TarjetaDebito t = this.entityManager.find(TarjetaDebito.class, id);
        return t;
    }

    @Override
    public void eliminar(Integer id) {
        TarjetaDebito t = buscarPorId(id);
        this.entityManager.remove(t);
    }

    @Override
    public void actualizar(TarjetaDebito tarjetaDebito) {
        this.entityManager.merge(tarjetaDebito);
    }

    @Override
    public void insertar(TarjetaDebito tarjetaDebito) {
        this.entityManager.persist(tarjetaDebito);
    }

}