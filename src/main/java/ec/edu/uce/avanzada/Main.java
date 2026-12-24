package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.application.PedidoService;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    ClienteService clienteService;

    @Inject
    PedidoService pedidoService;

  @Override
    public int run(String... args) throws Exception {
        // 1. Insertar Cliente con 3 Pedidos en cascada (CascadeType.PERSIST en Cliente.pedidos)
        Cliente cliente = new Cliente();
        cliente.setNombre("Ana Perez");
        cliente.setCedula("1723456789");

        Pedido p1 = new Pedido();
        p1.setNumero("PED-001");
        p1.setFecha(LocalDate.now());
        p1.setCliente(cliente);

        Pedido p2 = new Pedido();
        p2.setNumero("PED-002");
        p2.setFecha(LocalDate.now());
        p2.setCliente(cliente);

        Pedido p3 = new Pedido();
        p3.setNumero("PED-003");
        p3.setFecha(LocalDate.now());
        p3.setCliente(cliente);

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(p1);
        pedidos.add(p2);
        pedidos.add(p3);
        cliente.setPedidos(pedidos);

        clienteService.insertar(cliente);

        // 2. Insertar un Pedido directo asociado a un Cliente ya existente en BD
        Cliente clienteExistente = clienteService.buscarPorId(cliente.getId());

        Pedido p4 = new Pedido();
        p4.setNumero("PED-004");
        p4.setFecha(LocalDate.now());
        p4.setCliente(clienteExistente);

        pedidoService.insertar(p4);

        // 3. Consultas
        System.out.println(clienteService.buscarPorId(cliente.getId()));
        System.out.println(pedidoService.buscarPorId(p1.getId()));
        System.out.println(pedidoService.buscarPorId(p2.getId()));
        System.out.println(pedidoService.buscarPorId(p3.getId()));
        System.out.println(pedidoService.buscarPorId(p4.getId()));

        return 0;
    }
    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }
}