package com.envio.envio;

import com.envio.envio.model.Envio;
import com.envio.envio.repository.EnvioRepository;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("dev")
@Component
public class EnvioDataLoader implements CommandLineRunner {

    @Autowired
    EnvioRepository envioRepository;
    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();

        for(int i=0;i<15;i++){
            Envio envio = new Envio();

            envio.setIdPedido((long)(i + 1));

            Long idUsuarioAleatorio = (long) faker.number().numberBetween(1,31);
            envio.setIdUsuario(idUsuarioAleatorio);

            String direccionFalsa = faker.address().fullAddress();
            envio.setDireccion(direccionFalsa);

            String estadoFalso = faker.options().option("En preparacion ","En camino"," Entregado");
            envio.setEstado(estadoFalso);

            envioRepository.save(envio);

        }



    }
}
