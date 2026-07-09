package com.productos;


import com.productos.model.Producto;
import com.productos.repository.ProductoRepository;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("dev")
@Component
public class ProductosDataLoader  implements CommandLineRunner {

    @Autowired
    ProductoRepository productoRepository;
    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();


        for (int i = 0; i <31; i++) {
            Producto producto = new Producto();

            String nombreFalso = faker.commerce().productName();
            Integer precioFalso = faker.number().numberBetween(4000,1000000);
            String descripcionFalsa = faker.company().catchPhrase()+"Traido desde el mundo bilz y pap";
            String categoriaFalsa = faker.commerce().department();


            producto.setNombre(nombreFalso);
            producto.setPrecio(precioFalso);
            producto.setDescripcion(descripcionFalsa);
            producto.setCategoria(categoriaFalsa);

            productoRepository.save(producto);


        }
    }
}
