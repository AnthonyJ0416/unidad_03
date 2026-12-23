package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Cuenta;
import ec.edu.uce.avanzada.domain.model.TarjetaDebito;

public interface TarjetaDebitoRepository {
    public TarjetaDebito buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(TarjetaDebito tarjetaDebito);

    public void insertar(TarjetaDebito tarjetaDebito);
}
