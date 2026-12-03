package ar.edu.undec.adapter.service.vehiculo.controller;

import ar.edu.undec.adapter.service.vehiculo.mapper.VehiculoServiceMapper;
import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vehiculo.input.ListarVehiculosInput;
import vehiculo.modelo.Vehiculo;

import java.util.List;

@RestController
@RequestMapping("/vehiculos")
public class ListarVehiculosController {
    private final ListarVehiculosInput listarVehiculosInput;
    private final VehiculoServiceMapper vehiculoServiceMapper;

    public ListarVehiculosController(ListarVehiculosInput listarVehiculosInput,
                                     VehiculoServiceMapper vehiculoServiceMapper) {
        this.listarVehiculosInput = listarVehiculosInput;
        this.vehiculoServiceMapper = vehiculoServiceMapper;
    }

    @GetMapping
    public ResponseEntity<List<VehiculoDTO>> listarVehiculos() {
        List<Vehiculo> vehiculos = listarVehiculosInput.listarVehiculos();
        if (vehiculos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        List<VehiculoDTO> dtos = vehiculos.stream()
                .map(vehiculoServiceMapper::toDto)
                .toList();
        return ResponseEntity.ok(dtos);
    }
}
