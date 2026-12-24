package ec.edu.uce.avanzada.infraestructure.persist.repository;

import ec.edu.uce.avanzada.domain.model.Pedido;
import ec.edu.uce.avanzada.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public Pedido buscarPorId(Integer id) {
        return this.entityManager.find(Pedido.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Pedido pedido = buscarPorId(id);
        if (pedido != null) {
            this.entityManager.remove(pedido);
        }
    }

    @Override
    public void actualizar(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void insertar(Pedido pedido) {
        this.entityManager.persist(pedido);
    }
}