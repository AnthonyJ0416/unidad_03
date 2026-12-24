package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    ClienteRepository clienteRepository;

    public Cliente buscarPorId(Integer id) {
        return clienteRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.clienteRepository.eliminar(id);
    }

    public void actualizar(Cliente cliente) {
        this.clienteRepository.actualizar(cliente);
    }

    public void insertar(Cliente cliente) {
        this.clienteRepository.insertar(cliente);
    }
}