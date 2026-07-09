package puntos.puntos.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import puntos.puntos.service.PuntosService;

@RestController
@RequestMapping("/api/v1/puntos")
@Tag(name = "Puntos",description = "Operaciones relacionadas con los puntos")
public class PuntosController {

    private final PuntosService puntosService;

    public PuntosController(PuntosService puntosService){
        this.puntosService = puntosService;
    }

    @GetMapping("/verpuntos")
    @Operation(summary = "Obtener  los puntos del usuario",description = "listar los puntos de el usuario")
    public ResponseEntity<Long> verPuntos(@RequestParam Long idUsuario){
        Long punto = puntosService.puntosActuales(idUsuario);
        return  ResponseEntity.ok(punto);
    }

    @PostMapping("/acumularpuntos")
    @Operation(summary = "Acumular los puntos",description = "Acumular puntos usuarios")
    public ResponseEntity<String> acumularPuntos(
            @RequestParam Long idUsuario,
            @RequestParam Long cantidad){

        puntosService.acumularPorCompra(idUsuario, cantidad);
        return ResponseEntity.ok("Puntos acumulados!!");
    }

    @PostMapping("/canjearpuntos")
    @Operation(summary = "Canjear los puntos",description = "Canjear los puntos usuario")
    public ResponseEntity<String> canjearPuntos(
            @RequestParam Long idUsuario,
            @RequestParam Long cantidad){
        boolean completado = puntosService.canjearPuntos(idUsuario,cantidad);

        if(completado){
            return ResponseEntity.ok("Puntos canjeados correctamente");
        } else {
            return ResponseEntity.badRequest().body("No se pudo hacer el canje de sus puntos");

        }
    }





}
