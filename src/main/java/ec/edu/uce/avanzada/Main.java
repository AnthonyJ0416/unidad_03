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
        // insertarPersona sin pasaporte
        Persona persona1 = new Persona();
        persona1.setNombre("Pepito");
        persona1.setCedula("1717377574");
        this.personaService.insertar(persona1);

        // insertarPersona con pasaporte
        // insertarPersona sin pasaporte
        Persona persona2 = new Persona();
        persona2.setNombre("Pepito");
        persona2.setCedula("1717377574");
        this.personaService.insertar(persona2);
        
        Pasaporte pasaporte = new Pasaporte();
        pasaporte.setFechaEmision(LocalDate.now());
        pasaporte.setNumero("11111111-11");
        pasaporte.setPersona(persona2);
        this.pasaporteService.insertar(pasaporte);

        */

        Persona persona = this.personaService.buscarPorId(2);
        System.out.println(persona.toString());
        Pasaporte pasaporte = this.pasaporteService.buscarPorId(1);
        System.out.println(pasaporte.toString());
        return 0;
    }

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

}
