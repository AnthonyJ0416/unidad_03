package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.repository.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PasaporteService {
    @Inject
    PasaporteRepository pasaporteRepository;

    public Pasaporte buscarPorId(Integer id) {
        return pasaporteRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.pasaporteRepository.eliminar(id);
    }

    public void actualizar(Pasaporte pasaporte) {
        this.pasaporteRepository.actualizar(pasaporte);
    }

    public void insertar(Pasaporte pasaporte) {
        this.pasaporteRepository.insertar(pasaporte);
    }
}
