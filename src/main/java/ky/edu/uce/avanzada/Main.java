package ky.edu.uce.avanzada;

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
    

        Pasaporte pasaporte = this.pasaporteService.buscarporId(4);
        System.out.println(pasaporte.getNumero());
        System.out.println(pasaporte.getFechaEmision());

        return 0;
    }

}
