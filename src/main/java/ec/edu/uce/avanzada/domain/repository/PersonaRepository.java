package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Persona;

public interface PersonaRepository {
    public Persona buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Persona persona);

    public void insertar(Persona persona);
}