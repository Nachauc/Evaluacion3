package puntos.puntos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import puntos.puntos.model.Puntos;

import java.util.Optional;

@Repository
public interface PuntosRepository extends JpaRepository<Puntos,Long> {


    Optional<Puntos> findByIdUsuario(Long idUsuario);
}
