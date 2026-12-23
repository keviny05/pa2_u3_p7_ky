package ky.edu.uce.avanzada.infrestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import ky.edu.uce.avanzada.domain.model.Vehiculo;
import ky.edu.uce.avanzada.domain.repository.VehiculoRepository;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Vehiculo buscarporId(Integer id) {
        return this.entityManager.find(Vehiculo.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Vehiculo vehi = this.buscarporId(id);
        this.entityManager.remove(vehi);
    }

    @Override
    public void actualizar(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void crear(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

}
