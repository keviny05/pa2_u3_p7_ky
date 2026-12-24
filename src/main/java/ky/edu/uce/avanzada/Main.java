package ky.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import ky.edu.uce.avanzada.application.ClienteService;
import ky.edu.uce.avanzada.application.PedidoService;
import ky.edu.uce.avanzada.domain.model.Cliente;
import ky.edu.uce.avanzada.domain.model.Pedido;

@QuarkusMain
public class Main implements QuarkusApplication{

    @Inject
    private PedidoService pedidoService;

    @Inject 
    private ClienteService clienteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        
        Cliente cl1 = new Cliente();
        cl1.setCedula("4886156978");
        cl1.setNombre("Juan");

        Cliente cl2 = new Cliente();
        cl2.setCedula("4886156978");
        cl2.setNombre("Juan");

        Pedido ped1 = new Pedido();
        ped1.setFechaDelPedido(LocalDate.now());
        ped1.setNumero("Pe-001");
        ped1.setCliente(cl1);

        Pedido ped2 = new Pedido();
        ped2.setFechaDelPedido(LocalDate.now());
        ped2.setNumero("Pe-002");
        ped2.setCliente(cl1);

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(ped1);
        pedidos.add(ped2);

        cl1.setPedidos(pedidos);

        this.clienteService.crear(cl1);
        this.clienteService.crear(cl2);

        this.pedidoService.crear(ped1);
        this.pedidoService.crear(ped2);
        


        return 0;
    }

}
