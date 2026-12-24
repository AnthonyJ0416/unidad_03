package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Cliente;

public interface ClienteRepository {
    Cliente buscarPorId(Integer id);
    void eliminar(Integer id);
    void actualizar(Cliente cliente);
    void insertar(Cliente cliente);
}