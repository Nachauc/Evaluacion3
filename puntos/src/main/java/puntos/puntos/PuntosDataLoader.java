package puntos.puntos;


import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import puntos.puntos.model.Puntos;
import puntos.puntos.repository.PuntosRepository;

import java.time.Instant;
import java.util.Date;

@Profile("dev")
@Component
public class PuntosDataLoader implements CommandLineRunner {

    @Autowired
    PuntosRepository puntosRepository;
    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();


        for(int i = 1; i<= 20; i++) {
           Puntos puntos = new Puntos();


           puntos.setIdUsuario((long) i);

           Long cantidadFalsa = (long) faker.number().numberBetween(100,100000);

           puntos.setCantidad(cantidadFalsa);

           Instant instantFuturo = faker.date().future(365,java.util.concurrent.TimeUnit.DAYS).toInstant();
           Date vencimientoFalso = Date.from(instantFuturo);
            puntos.setVencimiento(vencimientoFalso);


            puntosRepository.save(puntos);



        }


    }
}
