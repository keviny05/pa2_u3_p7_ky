package ky.edu.uce.avanzada.infrestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import ky.edu.uce.avanzada.domain.model.Persona;
import ky.edu.uce.avanzada.domain.repository.PersonaRepository;

@ApplicationScoped
@Transactional
public class PersonaRepositoryImpl implements PersonaRepository {
    
    @Inject
    private EntityManager entityManager;

    @Override
    public Persona buscarporId(Integer id) {
        return this.entityManager.find(Persona.class, id);

    }

    @Override
    public void eliminar(Integer id) {
        Persona pers = this.buscarporId(id);
        this.entityManager.remove(pers);
    }

    @Override
    public void actualizar(Persona persona) {
        this.entityManager.merge(persona);
    }

    @Override
    public void crear(Persona persona) {

        this.entityManager.persist(persona);
    }


}
