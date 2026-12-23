package ky.edu.uce.avanzada.infrestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import ky.edu.uce.avanzada.domain.model.Matricula;
import ky.edu.uce.avanzada.domain.repository.MatriculaRepository;

@ApplicationScoped
@Transactional
public class MatriculaRepositoryImpl implements MatriculaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Matricula buscarporId(Integer id) {
        return this.entityManager.find(Matricula.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Matricula matr = this.buscarporId(id);
        this.entityManager.remove(matr);
    }

    @Override
    public void actualizar(Matricula matricula) {
        this.entityManager.merge(matricula);
    }

    @Override
    public void crear(Matricula matricula) {
        this.entityManager.persist(matricula);
    }

}
