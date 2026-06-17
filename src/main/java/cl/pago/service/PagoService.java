package cl.pago.service;

import cl.pago.dto.request.PagoRequestDTO;
import cl.pago.dto.response.PagoResponseDTO;
import cl.pago.model.Pago;
import cl.pago.repository.PagoRepository;
import cl.pago.webclient.SocioClient;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PagoService {

    private final PagoRepository pagoRepository;
    private final SocioClient socioClient;



    private PagoResponseDTO mapToDTO(Pago pago){
        Map<String, Object> socio = socioClient.obtenerSocioId(pago.getSocioId());

        String socioNombre = (String) socio.get("nombres") + " " + socio.get("apellidos");


        return new PagoResponseDTO(
                pago.getId(),
                socioNombre,
                pago.getCantidadPago(),
                pago.getFechaPago()
        );

    }

    public void eliminar(Long id){
        pagoRepository.deleteById(id);
    }

    public List<PagoResponseDTO> buscarTodo(){
        return pagoRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public PagoResponseDTO guardar(PagoRequestDTO dto){
        Map<String, Object> socio = socioClient.obtenerSocioId(dto.getSocioId());

        if (socio.isEmpty()){
            throw new RuntimeException("Socio no encontrado");
        }
        Pago pago = new Pago(
                null,
                dto.getSocioId(),
                dto.getCantidadPago(),
                dto.getFechaPago()
        );
        return mapToDTO(pagoRepository.save(pago));
    }

    public Optional<PagoResponseDTO> actualizar(Long id, PagoRequestDTO dto) {
        return pagoRepository.findById(id).map(existente -> {
            Map<String, Object> socio = socioClient.obtenerSocioId(dto.getSocioId());
            if (socio.isEmpty()){
                throw new RuntimeException("Socio no encontrado");
            }

            existente.setSocioId(dto.getSocioId());
            existente.setCantidadPago(dto.getCantidadPago());
            existente.setFechaPago(dto.getFechaPago());
            return mapToDTO(pagoRepository.save(existente));
        });
    }

    public Optional<PagoResponseDTO> buscarPorId(Long id){
        return pagoRepository.findById(id).map(this::mapToDTO);
    }
    public List<Pago> buscarPorSocio(Long id){
        return pagoRepository.findBySocioId(id);
    }
}
