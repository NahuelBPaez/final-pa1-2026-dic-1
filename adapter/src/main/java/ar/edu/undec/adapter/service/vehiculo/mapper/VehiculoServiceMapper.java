package ar.edu.undec.adapter.service.vehiculo.mapper;

import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import org.springframework.stereotype.Component;
import vehiculo.modelo.Vehiculo;

@Component
public class VehiculoServiceMapper {
    public Vehiculo toDomain(VehiculoDTO dto) {
        if (dto == null) {
            return null;
        }
        return Vehiculo.factory(
                dto.getPatente(),
                dto.getMarca(),
                dto.getFechaIngreso(),
                dto.getTipo(),
                dto.getTarifaDiaria()
        );
    }

    public VehiculoDTO toDto(Vehiculo vehiculo) {
        if (vehiculo == null) {
            return null;
        }
        return new VehiculoDTO(
                vehiculo.getId(),
                vehiculo.getPatente(),
                vehiculo.getMarca(),
                vehiculo.getFechaIngreso(),
                vehiculo.getTipo(),
                vehiculo.getTarifaDiaria()
        );
    }
}
