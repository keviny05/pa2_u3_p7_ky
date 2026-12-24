package ky.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import ky.edu.uce.avanzada.domain.model.Cliente;
import ky.edu.uce.avanzada.infrestructure.persistence.repository.ClienteRepositoryImpl;

@ApplicationScoped
public class ClienteService {
    
    @Inject
    private ClienteRepositoryImpl clie;

    public Cliente buscarporId(Integer id) {
        return this.clie.buscarporId(id);
    }

    public void eliminar(Integer id) {
        this.clie.eliminar(id);
    }

    public void actualizar(Cliente cliente) {
        this.clie.actualizar(cliente);
    }

    public void crear(Cliente cliente) {
        this.clie.crear(cliente);
    }


}
