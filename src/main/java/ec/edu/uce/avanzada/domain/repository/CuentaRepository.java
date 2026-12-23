package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Cuenta;

public interface CuentaRepository {
    public Cuenta buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Cuenta cuenta);

    public void insertar(Cuenta cuenta);
}