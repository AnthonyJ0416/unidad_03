package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Pedido;

public interface PedidoRepository {
    Pedido buscarPorId(Integer id);
    void eliminar(Integer id);
    void actualizar(Pedido pedido);
    void insertar(Pedido pedido);
}