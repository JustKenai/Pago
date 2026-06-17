package cl.pago.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class PagoResponseDTO {

    private Long id;
    private String socio;
    private Integer cantidadPago;
    private LocalDate fechaPago;

}
