package ky.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import ky.edu.uce.avanzada.domain.model.Vehiculo;
import ky.edu.uce.avanzada.domain.repository.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {

    @Inject
    private VehiculoRepository vehi;

    public Vehiculo buscarporId(Integer id) {
        return this.vehi.buscarporId(id);
    }

    public void eliminar(Integer id) {
        this.vehi.eliminar(id);
    }

    public void actualizar(Vehiculo vehiculo) {
        this.vehi.actualizar(vehiculo);
    }

    public void crear(Vehiculo vehiculo) {
        this.vehi.crear(vehiculo);
    }

}
