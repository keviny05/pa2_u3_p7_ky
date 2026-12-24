package ky.edu.uce.avanzada.domain.repository;

import ky.edu.uce.avanzada.domain.model.Pedido;

public interface PedidoRepository {

    public Pedido buscarporId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Pedido pedido);

    public void crear(Pedido pedido);
    

}
