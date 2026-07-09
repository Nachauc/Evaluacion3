package com.resena.resena;


import com.resena.resena.model.Resena;
import com.resena.resena.repository.ResenaRepository;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Random;

@Profile("dev")
@Component
public class ResenaDataLoader implements CommandLineRunner {

    @Autowired
    private ResenaRepository resenaRepository;



    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();
        Random random = new Random();



        //generar reseña
        for(int i=0;i< 30; i++){
            Resena resena = new Resena();

            Long idUsuarioAleatorio = (long) faker.number().numberBetween(1,21);

            Long idProductoAleatorio =(long) faker.number().numberBetween(1,21);

            Integer estrellaFalsas = faker.number().numberBetween(1,6);

            String comentarioFalso = faker.yoda().quote();

            resena.setIdUsuario(idUsuarioAleatorio);
            resena.setIdProducto(idProductoAleatorio);
            resena.setEstrellas(estrellaFalsas);
            resena.setComentario(comentarioFalso);

            resenaRepository.save(resena);



        }
    }


}
