package ky.edu.uce.avanzada.infrestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import ky.edu.uce.avanzada.domain.model.Pasaporte;
import ky.edu.uce.avanzada.domain.repository.PasaporteRepository;

@ApplicationScoped
@Transactional
public class PasaporteRepositoryImpl implements PasaporteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Pasaporte buscarporId(Integer id) {
        return this.entityManager.find(Pasaporte.class, id);

    }

    @Override
    public void eliminar(Integer id) {
        Pasaporte pasa = this.buscarporId(id);
        this.entityManager.remove(pasa);
    }

    @Override
    public void actualizar(Pasaporte pasaporte) {
        this.entityManager.merge(pasaporte);
    }

    @Override
    public void crear(Pasaporte pasaporte) {

        this.entityManager.persist(pasaporte);
    }

}
