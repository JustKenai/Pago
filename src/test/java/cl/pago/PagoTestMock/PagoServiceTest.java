package cl.pago.PagoTestMock;

import cl.pago.dto.request.PagoRequestDTO;
import cl.pago.dto.response.PagoResponseDTO;
import cl.pago.model.Pago;
import cl.pago.repository.PagoRepository;
import cl.pago.service.PagoService;
import cl.pago.webclient.SocioClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

public class PagoServiceTest {

    @Mock
    private PagoRepository pagoRepository;

    @Mock
    private SocioClient socioClient;

    @InjectMocks
    private PagoService pagoService;

    @Test
    void deberiaGuardarPago() {
        PagoRequestDTO dto = PagoServiceMock.crearPagoRequest(1L, 20000, LocalDate.now());

        Map<String, Object> socio = Map.of("nombres", "Juan", "apellidos", "Pérez");
        when(socioClient.obtenerSocioId(1L)).thenReturn(socio);

        Pago pagoGuardado = PagoServiceMock.crearPago(1L, dto.getSocioId(), dto.getCantidadPago(), dto.getFechaPago());
        when(pagoRepository.save(any(Pago.class))).thenReturn(pagoGuardado);

        PagoResponseDTO resultado = pagoService.guardar(dto);

        assertEquals("Juan Pérez", resultado.getSocio());
        assertEquals(20000, resultado.getCantidadPago());
        verify(pagoRepository).save(any(Pago.class));
    }

    @Test
    void deberiaActualizarPago() {
        Pago existente = PagoServiceMock.crearPago(1L, 1L, 15000, LocalDate.now().minusDays(1));
        PagoRequestDTO dto = PagoServiceMock.crearPagoRequest(2L, 30000, LocalDate.now());

        Map<String, Object> socio = Map.of("nombres", "Ana", "apellidos", "Gómez");
        when(pagoRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(socioClient.obtenerSocioId(2L)).thenReturn(socio);
        when(pagoRepository.save(any(Pago.class))).thenReturn(existente);

        Optional<PagoResponseDTO> resultado = pagoService.actualizar(1L, dto);

        assertTrue(resultado.isPresent());
        assertEquals("Ana Gómez", resultado.get().getSocio());
        assertEquals(30000, resultado.get().getCantidadPago());
        verify(pagoRepository).findById(1L);
        verify(pagoRepository).save(any(Pago.class));
    }

    @Test
    void deberiaEliminarPago() {
        pagoService.eliminar(1L);
        verify(pagoRepository).deleteById(1L);
    }

    @Test
    void deberiaBuscarTodosLosPagos() {
        Pago p1 = PagoServiceMock.crearPago(1L, 1L, 20000, LocalDate.now());
        Pago p2 = PagoServiceMock.crearPago(2L, 2L, 30000, LocalDate.now().minusDays(1));

        Map<String, Object> socio = Map.of("nombres", "Pedro", "apellidos", "López");
        when(pagoRepository.findAll()).thenReturn(List.of(p1, p2));
        when(socioClient.obtenerSocioId(any(Long.class))).thenReturn(socio);

        List<PagoResponseDTO> resultado = pagoService.buscarTodo();

        assertEquals(2, resultado.size());
        assertEquals("Pedro López", resultado.get(0).getSocio());
        verify(pagoRepository).findAll();
    }

    @Test
    void deberiaBuscarPagoPorId() {
        Pago pago = PagoServiceMock.crearPago(1L, 1L, 25000, LocalDate.now());

        Map<String, Object> socio = Map.of("nombres", "Carlos", "apellidos", "Ramírez");
        when(pagoRepository.findById(1L)).thenReturn(Optional.of(pago));
        when(socioClient.obtenerSocioId(1L)).thenReturn(socio);

        Optional<PagoResponseDTO> resultado = pagoService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Carlos Ramírez", resultado.get().getSocio());
        assertEquals(25000, resultado.get().getCantidadPago());
        verify(pagoRepository).findById(1L);
    }
}
