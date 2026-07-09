package Pagos.pagos.controller;


import Pagos.pagos.dto.PagoRequest;
import Pagos.pagos.model.Pago;
import Pagos.pagos.service.PagoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pagos")
@Tag(name = "Pagos",description = "Operaciones relacionadas con los Pagos")
public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @PostMapping
    @Operation(summary = "Crear pagos",description = "Crear los pagos")
    public ResponseEntity<Pago> crearPago(@RequestBody PagoRequest request){
        Pago nuevoPago = pagoService.procesarPago(request);
        return new ResponseEntity<>(nuevoPago, HttpStatus.CREATED);

    }

    @GetMapping
    @Operation(summary = "Obtener todos los pagos",description = "lista todos los pagos")
    public List<Pago> listarPagos(){
        return pagoService.listarTodos();

    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por Id",description = "Buscar por ID")
    public ResponseEntity<Pago> buscarPorId(@PathVariable Long id){
        Pago pago = pagoService.obtenerPorId(id);
        return pago != null ? ResponseEntity.ok(pago) : ResponseEntity.notFound().build();
    }



}
