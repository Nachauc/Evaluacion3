package com.pedidos;

import com.pedidos.model.Pedido;
import com.pedidos.repository.PedidoRepository;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("dev")
@Component
public class PedidoDataLoader implements CommandLineRunner {
    @Autowired
    PedidoRepository pedidoRepository;
    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();

        pedidoRepository.deleteAll();

        for(int i=0;i<30;i++){
            Pedido pedido = new Pedido();

            Long idProductoRandom = (long) faker.number().numberBetween(1,31);
            String nombreProductoFalso = faker.commerce().productName();
            Long idUsuarioRandom = (long) faker.number().numberBetween(1,31);
            Integer cantidadRandom = faker.number().numberBetween(1,31);

            pedido.setProductoId(idProductoRandom);
            pedido.setNombreProducto(nombreProductoFalso);
            pedido.setUsuarioId(idUsuarioRandom);
            pedido.setCantidad(cantidadRandom);

            pedidoRepository.save(pedido);

        }






    }
}
