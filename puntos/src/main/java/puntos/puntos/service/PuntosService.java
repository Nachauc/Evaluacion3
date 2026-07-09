package puntos.puntos.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import puntos.puntos.model.Puntos;
import puntos.puntos.repository.PuntosRepository;
import puntos.puntos.webclient.UsuarioClient;

import java.util.Date;
import java.util.Map;

@Service
public class PuntosService {

    private static final Logger log = LoggerFactory.getLogger(PuntosService.class);

    private final PuntosRepository puntosRepository;
    private final UsuarioClient usuarioClient;

    public PuntosService(PuntosRepository puntosRepository, UsuarioClient usuarioClient){
        this.puntosRepository = puntosRepository;
        this.usuarioClient = usuarioClient;
    }
    public Long puntosActuales(Long idUsuario){
        return puntosRepository.findById(idUsuario)
                .map(Puntos::getCantidad)
                .orElse(0L);

    }

    @Transactional
    public void acumularPorCompra(Long idUsuario, Long puntosNuevos){
        validarUsuarioExiste(idUsuario);

        Puntos puntos = puntosRepository.findByIdUsuario(idUsuario)
                .orElse(new Puntos(idUsuario, 0L, new Date()));

        //se suma los puntos
        puntos.setCantidad(puntos.getCantidad()+ puntosNuevos);

        puntosRepository.save(puntos);



    }

    @Transactional
    public boolean canjearPuntos(Long idUsuario, Long puntosACanjear){
        validarUsuarioExiste(idUsuario);

        Puntos puntos = puntosRepository.findByIdUsuario(idUsuario).orElse(null);


        if(puntos == null || puntos.getCantidad()< puntosACanjear){
            return false;
        }

        puntos.setCantidad(puntos.getCantidad()- puntosACanjear);
        puntosRepository.save(puntos);

        return true;



    }

    private void validarUsuarioExiste(Long idUsuario) {
        log.info("Validando existencia del usuario: {}", idUsuario);
        Map<String, Object> usuario = usuarioClient.obtenerUsuarioId(idUsuario);
        if (usuario == null || usuario.isEmpty()) {
            throw new RuntimeException("No se puede procesar la operación: el usuario con id " + idUsuario + " no existe");
        }
    }


}
