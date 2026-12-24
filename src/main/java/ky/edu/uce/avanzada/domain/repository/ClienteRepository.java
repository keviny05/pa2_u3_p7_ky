package ky.edu.uce.avanzada.domain.repository;

import ky.edu.uce.avanzada.domain.model.Cliente;

public interface ClienteRepository {
    
    public Cliente buscarporId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Cliente cliente);

    public void crear(Cliente cliente);

}
