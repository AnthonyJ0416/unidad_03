package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.TarjetaDebito;
import ec.edu.uce.avanzada.domain.repository.TarjetaDebitoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TarjetaDebitoService {
    @Inject
    TarjetaDebitoRepository tarjetaDebitoRepository;

    public TarjetaDebito buscarPorId(Integer id) {
        return tarjetaDebitoRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.tarjetaDebitoRepository.eliminar(id);
    }

    public void actualizar(TarjetaDebito TarjetaDebito) {
        this.tarjetaDebitoRepository.actualizar(TarjetaDebito);
    }

    public void insertar(TarjetaDebito TarjetaDebito) {
        this.tarjetaDebitoRepository.insertar(TarjetaDebito);
    }
}
