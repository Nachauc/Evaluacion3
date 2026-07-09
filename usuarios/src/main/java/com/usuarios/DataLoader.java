package com.usuarios;

import com.usuarios.model.Usuario;
import com.usuarios.repository.UsuarioRepository;
import net.datafaker.Faker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Random;

@Profile("dev")
@Component
public class DataLoader  implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public void run(String...args) throws Exception{
        Faker faker = new Faker();
        Random random = new Random();

        for(int i=0;i<21;i++){
            Usuario  usuario = new Usuario();
            String nombreFalso = faker.name().fullName();
            String correoFalso = faker.internet().emailAddress();
            String passwordFalso = faker.internet().password();
            String tipoFalso = faker.options().option("cliente");

            usuario.setNombre(nombreFalso);
            usuario.setCorreo(correoFalso);
            usuario.setPassword(passwordEncoder.encode(passwordFalso));
            usuario.setTipoDeUsuario(tipoFalso);



            usuarioRepository.save(usuario);

            if (i == 0) {
                log.info("Usuario de prueba generado -> correo: {} | password: {}", correoFalso, passwordFalso);
            }
        }



    }

}