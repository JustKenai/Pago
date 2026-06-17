package cl.pago.PagoTestMock;

import cl.pago.dto.request.PagoRequestDTO;
import cl.pago.dto.response.PagoResponseDTO;
import cl.pago.model.Pago;

import java.time.LocalDate;

public class PagoServiceMock {

    public static Pago crearPago(Long id, Long socioId, Integer cantidadPago, LocalDate fechaPago) {
        return new Pago(id, socioId, cantidadPago, fechaPago);
    }

    public static PagoRequestDTO crearPagoRequest(Long socioId, Integer cantidadPago, LocalDate fechaPago) {
        return new PagoRequestDTO(socioId, cantidadPago, fechaPago);
    }

    public static PagoResponseDTO crearPagoResponse(Long id, String socioNombre, Integer cantidadPago, LocalDate fechaPago) {
        return new PagoResponseDTO(id, socioNombre, cantidadPago, fechaPago);
    }
}
