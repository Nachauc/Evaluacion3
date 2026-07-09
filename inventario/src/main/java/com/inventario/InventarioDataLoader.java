package com.inventario;

import com.inventario.model.Inventario;
import com.inventario.repository.InventarioRepository;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;


@Profile("dev")
@Component
public class InventarioDataLoader implements CommandLineRunner {
    @Autowired
    private InventarioRepository inventarioRepository;

    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();

        for (int i = 0; i < 20; i++) {
            long idProductoFalso = (long) (i + 1);

            if (inventarioRepository.findByIdProducto(idProductoFalso).isPresent()) {
                continue;
            }

            Inventario inventario = new Inventario();
            inventario.setIdProducto(idProductoFalso);

            Integer stockFalso = faker.number().numberBetween(0, 500);
            inventario.setStockDisponible(stockFalso);

            inventarioRepository.save(inventario);
        }
    }
}
