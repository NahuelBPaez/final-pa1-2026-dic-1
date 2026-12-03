package ar.edu.undec.adapter.service.vehiculo;

import ar.edu.undec.adapter.factory.FactoryVehiculoAdapter;
import ar.edu.undec.adapter.service.vehiculo.controller.ListarVehiculosController;
import ar.edu.undec.adapter.service.vehiculo.mapper.VehiculoServiceMapper;
import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import vehiculo.input.ListarVehiculosInput;
import vehiculo.modelo.Vehiculo;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListarVehiculosControllerTest {
    @Mock
    private ListarVehiculosInput listarVehiculosInput;

    @Mock
    private VehiculoServiceMapper vehiculoServiceMapper;

    @InjectMocks
    private ListarVehiculosController listarVehiculosController;

    @Test
    void listarVehiculos_CuandoHayVehiculos_Retorna200Ok() {
        List<Vehiculo> vehiculos = FactoryVehiculoAdapter.sampleManyCore(1);
        List<VehiculoDTO> dtos = List.of(FactoryVehiculoAdapter.sampleDTO(1));
        when(listarVehiculosInput.listarVehiculos()).thenReturn(vehiculos);
        when(vehiculoServiceMapper.toDto(vehiculos.get(0))).thenReturn(dtos.get(0));

        ResponseEntity<List<VehiculoDTO>> response = listarVehiculosController.listarVehiculos();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(dtos, response.getBody());
        verify(listarVehiculosInput).listarVehiculos();
    }

    @Test
    void listarVehiculos_CuandoListaVacia_Retorna204NoContent() {
        when(listarVehiculosInput.listarVehiculos()).thenReturn(List.of());

        ResponseEntity<List<VehiculoDTO>> response = listarVehiculosController.listarVehiculos();

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(listarVehiculosInput).listarVehiculos();
    }
}
