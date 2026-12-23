package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.CuentaService;
import ec.edu.uce.avanzada.application.TarjetaDebitoService;
import ec.edu.uce.avanzada.domain.model.Cuenta;
import ec.edu.uce.avanzada.domain.model.TarjetaDebito;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    CuentaService cuentaService;

    @Inject
    TarjetaDebitoService tarjetaDebitoService;

    @Override
    public int run(String... args) throws Exception {
        System.out.println("hola quarkus");

        // Insertar Cuenta sin TarjetaDebito
        Cuenta cuenta1 = new Cuenta();
        cuenta1.setNumero("001-100001");
        cuenta1.setCedulaTitular("1717377574");
        cuenta1.setSaldo(500.0);
        this.cuentaService.insertar(cuenta1);

        // Insertar Cuenta con TarjetaDebito
        Cuenta cuenta2 = new Cuenta();
        cuenta2.setNumero("001-100002");
        cuenta2.setCedulaTitular("1717377574");
        cuenta2.setSaldo(1200.0);
        this.cuentaService.insertar(cuenta2);

        TarjetaDebito tarjetaDebito = new TarjetaDebito();
        tarjetaDebito.setNumero("11111111-11");
        tarjetaDebito.setFechaVencimiento(LocalDate.now().plusYears(4));
        tarjetaDebito.setCodigoSeguridad("123");
        tarjetaDebito.setCuenta(cuenta2);
        this.tarjetaDebitoService.insertar(tarjetaDebito);

        // Consulta final
        Cuenta cuentaConsultada = this.cuentaService.buscarPorId(cuenta2.getId());
        System.out.println(cuentaConsultada != null ? cuentaConsultada.toString() : "Cuenta no encontrada");

        TarjetaDebito tarjetaConsultada = this.tarjetaDebitoService.buscarPorId(tarjetaDebito.getId());
        System.out.println(tarjetaConsultada != null ? tarjetaConsultada.toString() : "TarjetaDebito no encontrada");

        return 0;
    }

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }
}
