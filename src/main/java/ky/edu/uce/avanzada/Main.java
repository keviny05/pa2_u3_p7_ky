package ky.edu.uce.avanzada;

import java.time.LocalDate;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import ky.edu.uce.avanzada.application.PasaporteService;
import ky.edu.uce.avanzada.application.PersonaService;
import ky.edu.uce.avanzada.domain.model.Pasaporte;
import ky.edu.uce.avanzada.domain.model.Persona;

@QuarkusMain
public class Main implements QuarkusApplication{

    @Inject
    private PersonaService personaService;

    @Inject 
    private PasaporteService pasaporteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
    

        // Insertar persona sin pasaporte

        /* 
        Persona persona1 = new Persona();
        persona1.setCedula("1714258748");
        persona1.setNombre("Juan Perez");

        this.personaService.crear(persona1);
        */

        //Insertar persona con pasaporte

        /* 
        Persona persona2 = new Persona();
        persona2.setCedula("1718871657");
        persona2.setNombre("Mateo Villena");

        //this.personaService.crear(persona2);

        Pasaporte pasaporte = new Pasaporte();
        pasaporte.setFechaEmision(LocalDate.now());
        pasaporte.setNumero("0054");
        pasaporte.setPersona(persona2);

        this.pasaporteService.crear(pasaporte);
        */

        Persona persona = this.personaService.buscarporId(2);
        System.out.println(persona);
        Pasaporte pasaporte = this.pasaporteService.buscarporId(4);
        System.out.println(pasaporte);

        return 0;
    }

}
