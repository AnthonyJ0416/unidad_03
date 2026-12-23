package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    PersonaService personaService;
    @Inject
    PasaporteService pasaporteService;

    @Override
    public int run(String... args) throws Exception {
/* 
        System.out.println("hola quarkus");

        // insertarPersona con pasaporte
        // insertarPersona sin pasaporte
        Persona persona2 = new Persona();
        persona2.setNombre("Pepito");
        persona2.setCedula("1717377574");
        this.personaService.insertar(persona2);

        Pasaporte pasaporte2 = new Pasaporte();
        pasaporte2.setFechaEmision(LocalDate.now());
        pasaporte2.setNumero("11111111-11");
        pasaporte2.setPersona(persona2);
        this.pasaporteService.insertar(pasaporte2);

        /*
         * Persona persona = this.personaService.buscarPorId(2);
         * System.out.println(persona.toString());
         * Pasaporte pasaporte = this.pasaporteService.buscarPorId(1);
         * System.out.println(pasaporte.toString());
         * 
         */


        Pasaporte pass = this.pasaporteService.buscarPorId(2);
        System.out.println(pass.getNumero());
        System.out.println(pass.getFechaEmision());

        /* 
        Persona per = pass.getPersona();
        System.err.println(per.toString());

        */

        return 0;
    }

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

}
