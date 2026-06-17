package cl.pago.controller;

import cl.pago.dto.request.PagoRequestDTO;
import cl.pago.dto.response.PagoResponseDTO;
import cl.pago.service.PagoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pago")
@RequiredArgsConstructor
@Tag(name = "Pagos", description = "Operaciones relacionadas con los pagos")
public class PagoController {

    @Autowired
    private final PagoService pagoService;

    @GetMapping("/{id}")
    @Operation(summary = "Buscar pago por Id", description = "Obtiene buscar un pago por su Id.")
    public ResponseEntity<?> buscar(@PathVariable Long id){
        return ResponseEntity.ok(pagoService.buscarPorId(id));
    }

    @GetMapping
    @Operation(summary = "Buscar todos los pagos", description = "Obtiene una lista de todos los pagos.")
    public ResponseEntity<?> buscarTodo(){
        return ResponseEntity.ok(pagoService.buscarTodo());
    }

    @PostMapping
    @Operation(summary = "Agregar pago", description = "Obtiene agregar pago.")
    public ResponseEntity<?> agregar(@Valid @RequestBody PagoRequestDTO dto) {
        return ResponseEntity.status(201).body(pagoService.guardar(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar pago", description = "Obtiene elimnar un pago por su Id.")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        if (pagoService.buscarPorId(id).isEmpty()){
            return ResponseEntity.notFound().build();
        }
        pagoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar pago", description = "Obtiene actualizar un pago por su Id.")
    public ResponseEntity<PagoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody PagoRequestDTO dto) {
        return pagoService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar/socio/{id}")
    @Operation(summary = "Buscar pago por Socio", description = "Obtiene buscar un pago por el id del socio.")
    public ResponseEntity<?> buscarPorSocio(@PathVariable Long id){
        return ResponseEntity.ok(pagoService.buscarPorSocio(id));
    }
}
