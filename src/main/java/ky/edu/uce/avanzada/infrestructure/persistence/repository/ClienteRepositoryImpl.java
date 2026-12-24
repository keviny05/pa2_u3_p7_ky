package ky.edu.uce.avanzada.infrestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import ky.edu.uce.avanzada.domain.model.Cliente;
import ky.edu.uce.avanzada.domain.model.Matricula;
import ky.edu.uce.avanzada.domain.repository.ClienteRepository;

@ApplicationScoped
@Transactional
public class ClienteRepositoryImpl implements ClienteRepository {
    
    @Inject
    private EntityManager entityManager;

    @Override
    public Cliente buscarporId(Integer id) {
        return this.entityManager.find(Cliente.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Cliente clie = this.buscarporId(id);
        this.entityManager.remove(clie);
    }

    @Override
    public void actualizar(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void crear(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

}
