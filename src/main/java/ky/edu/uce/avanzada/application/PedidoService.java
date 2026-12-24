package ky.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import ky.edu.uce.avanzada.domain.model.Cliente;
import ky.edu.uce.avanzada.domain.model.Pedido;
import ky.edu.uce.avanzada.infrestructure.persistence.repository.ClienteRepositoryImpl;
import ky.edu.uce.avanzada.infrestructure.persistence.repository.PedidoRepositoryImpl;

@ApplicationScoped
public class PedidoService {

    
    @Inject
    private PedidoRepositoryImpl pedi;

    public Pedido buscarporId(Integer id) {
        return this.pedi.buscarporId(id);
    }

    public void eliminar(Integer id) {
        this.pedi.eliminar(id);
    }

    public void actualizar(Pedido pedido) {
        this.pedi.actualizar(pedido);
    }

    public void crear(Pedido pedido) {
        this.pedi.crear(pedido);
    }

}
