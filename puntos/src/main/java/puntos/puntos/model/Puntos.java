package puntos.puntos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Puntos {
    @Id
    @Column(name = "idUsuario")
    private Long idUsuario;
    @Column(name = "cantidad")
    private Long cantidad;
    @Column(name = "vencimiento")
    private Date vencimiento;

}
