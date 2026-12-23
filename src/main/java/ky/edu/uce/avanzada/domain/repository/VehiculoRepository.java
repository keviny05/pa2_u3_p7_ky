package ky.edu.uce.avanzada.domain.repository;

import ky.edu.uce.avanzada.domain.model.Vehiculo;

public interface VehiculoRepository {

    public Vehiculo buscarporId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Vehiculo vehiculo);

    public void crear(Vehiculo vehiculo);

}
