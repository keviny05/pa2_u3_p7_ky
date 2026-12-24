package ky.edu.uce.avanzada.infrestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import ky.edu.uce.avanzada.domain.model.Cliente;
import ky.edu.uce.avanzada.domain.model.Pedido;
import ky.edu.uce.avanzada.domain.repository.PedidoRepository;

@ApplicationScoped
@Transactional
public class PedidoRepositoryImpl implements PedidoRepository{
    
    @Inject
    private EntityManager entityManager;

    @Override
    public Pedido buscarporId(Integer id) {
        return this.entityManager.find(Pedido.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Pedido pedi = this.buscarporId(id);
        this.entityManager.remove(pedi);
    }

    @Override
    public void actualizar(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void crear(Pedido pedido) {
        this.entityManager.persist(pedido);
    }


}
