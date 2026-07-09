package puntos.puntos.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public class PuntosRequest {

    @NotNull(message = "El id del usuario es obligatorio")
    private Long idUsuario;


    public PuntosRequest (){}

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }


}
