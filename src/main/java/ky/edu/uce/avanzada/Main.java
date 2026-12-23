package ky.edu.uce.avanzada;

import java.time.LocalDate;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import ky.edu.uce.avanzada.application.MatriculaService;
import ky.edu.uce.avanzada.application.VehiculoService;
import ky.edu.uce.avanzada.domain.model.Matricula;
import ky.edu.uce.avanzada.domain.model.Vehiculo;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private VehiculoService vehiculoService;

    @Inject
    private MatriculaService matriculaService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        // Insertar vehiculo sin matricula
        Vehiculo vehiculo1 = new Vehiculo();
        vehiculo1.setMarca("Chevrolet");
        vehiculo1.setPlaca("PBA-1234");
        this.vehiculoService.crear(vehiculo1);

        // Insertar vehiculo con matricula (la cascada guarda el vehiculo)
        Vehiculo vehiculo2 = new Vehiculo();
        vehiculo2.setMarca("Kia");
        vehiculo2.setPlaca("PCD-5678");

        Matricula matricula = new Matricula();
        matricula.setFechaEmision(LocalDate.now());
        matricula.setNumero("0054");
        matricula.setVehiculo(vehiculo2);
        this.matriculaService.crear(matricula);

        // Buscar por id
        System.out.println(this.vehiculoService.buscarporId(vehiculo1.getId()));
        System.out.println(this.matriculaService.buscarporId(matricula.getId()));

        return 0;
    }
}
