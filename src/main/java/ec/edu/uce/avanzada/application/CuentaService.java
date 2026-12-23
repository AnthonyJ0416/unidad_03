package ec.edu.uce.avanzada.application;


import ec.edu.uce.avanzada.domain.model.Cuenta;
import ec.edu.uce.avanzada.domain.repository.CuentaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaService {
    @Inject
    CuentaRepository CuentaRepository;

    public Cuenta buscarPorId(Integer id) {
        return CuentaRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.CuentaRepository.eliminar(id);
    }

    public void actualizar(Cuenta Cuenta) {
        this.CuentaRepository.actualizar(Cuenta);
    }

    public void insertar(Cuenta Cuenta) {
        this.CuentaRepository.insertar(Cuenta);
    }
}
