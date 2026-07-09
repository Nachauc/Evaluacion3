package com.reclamos.reclamos;


import com.reclamos.reclamos.model.Reclamos;
import com.reclamos.reclamos.repository.ReclamosRepository;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Date;
import java.util.concurrent.TimeUnit;

@Profile("dev")
@Component
public class reclamosDataLoader  implements CommandLineRunner {

    @Autowired
    ReclamosRepository reclamosRepository;

    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();

        for(int i = 0; i< 15; i++){
            Reclamos reclamos = new Reclamos();

            String nombreFalso = faker.name().fullName();


            java.time.Instant instantFalso = faker.date().past(40,java.util.concurrent.TimeUnit.DAYS).toInstant();

            Date fechaFalsa = Date.from(instantFalso);



            String reclamoFalso = " Error 40 PEBCAK" + faker.lorem().paragraph(2);

            Long pedidoIdFalso = (long) faker.number().numberBetween(1, 21);

            reclamos.setNombreUsuario(nombreFalso);
            reclamos.setFechaReclamo(fechaFalsa);
            reclamos.setDescripcionReclamo(reclamoFalso);
            reclamos.setPedidoId(pedidoIdFalso);


            reclamosRepository.save(reclamos);
        }
    }




}
