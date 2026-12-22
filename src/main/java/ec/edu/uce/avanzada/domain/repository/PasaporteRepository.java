package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Pasaporte;

public interface PasaporteRepository {
    public Pasaporte buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Pasaporte pasaporte);

    public void insertar(Pasaporte pasaporte);
}
