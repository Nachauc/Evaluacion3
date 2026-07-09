package com.wishlist;

import com.wishlist.model.Wishlist;
import com.wishlist.repository.WishlistRepository;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("dev")
@Component
public class WishlistDataLoader implements CommandLineRunner {

    @Autowired
    WishlistRepository wishlistRepository;

    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();

        for (int i = 1; i <= 20; i++) {
            Wishlist wishlist = new Wishlist();


            Long idUsuarioAleatorio = (long) faker.number().numberBetween(1, 31);
            wishlist.setUsuarioId(idUsuarioAleatorio);
            Long idProductoAleatorio = (long) faker.number().numberBetween(1, 31);
            wishlist.setProductoId(idProductoAleatorio);

            String nombreProductoFalso = faker.commerce().productName();
            wishlist.setNombreProducto(nombreProductoFalso);

            wishlistRepository.save(wishlist);
        }
    }

}
