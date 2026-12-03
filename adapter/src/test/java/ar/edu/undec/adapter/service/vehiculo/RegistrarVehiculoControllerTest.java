package ar.edu.undec.adapter.service.vehiculo;

import ar.edu.undec.adapter.factory.FactoryVehiculoAdapter;
import ar.edu.undec.adapter.handler.GeneralExceptionHandler;
import ar.edu.undec.adapter.service.vehiculo.controller.RegistrarVehiculoController;
import ar.edu.undec.adapter.service.vehiculo.mapper.VehiculoServiceMapper;
import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import vehiculo.input.RegistrarVehiculoInput;
import vehiculo.exception.PatenteNulaException;
import vehiculo.exception.VehiculoDuplicadoException;
import vehiculo.modelo.Vehiculo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RegistrarVehiculoControllerTest {

    @Mock
    private RegistrarVehiculoInput registrarVehiculoInput;

    @Mock
    private VehiculoServiceMapper vehiculoServiceMapper;

    @InjectMocks
    private RegistrarVehiculoController registrarVehiculoController;

    @Test
    void registrar_DatosValidos_Devuelve201Created() {
        VehiculoDTO requestDto = FactoryVehiculoAdapter.sampleDTO(1);
        Vehiculo vehiculoCore = FactoryVehiculoAdapter.sampleCore(1);

        when(vehiculoServiceMapper.toDomain(requestDto)).thenReturn(vehiculoCore);
        when(registrarVehiculoInput.registrar(vehiculoCore)).thenReturn(vehiculoCore);
        when(vehiculoServiceMapper.toDto(vehiculoCore)).thenReturn(requestDto);

        ResponseEntity<?> response = registrarVehiculoController.registrar(requestDto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void registrar_ErrorDeDominio_Devuelve400BadRequest() {
        VehiculoDTO requestDto = FactoryVehiculoAdapter.sampleDTO(1);
        Vehiculo vehiculoCore = FactoryVehiculoAdapter.sampleCore(1);
        when(vehiculoServiceMapper.toDomain(requestDto)).thenReturn(vehiculoCore);
        when(registrarVehiculoInput.registrar(vehiculoCore)).thenThrow(new PatenteNulaException());
        GeneralExceptionHandler exceptionHandler = new GeneralExceptionHandler();

        PatenteNulaException exception = assertThrows(
                PatenteNulaException.class,
                () -> registrarVehiculoController.registrar(requestDto)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exceptionHandler.handlerBadRequest(exception).getStatusCode());
        verify(registrarVehiculoInput).registrar(vehiculoCore);
    }

    @Test
    void registrar_VehiculoDuplicado_Devuelve409Conflict() {
        VehiculoDTO requestDto = FactoryVehiculoAdapter.sampleDTO(1);
        Vehiculo vehiculoCore = FactoryVehiculoAdapter.sampleCore(1);
        when(vehiculoServiceMapper.toDomain(requestDto)).thenReturn(vehiculoCore);
        when(registrarVehiculoInput.registrar(vehiculoCore)).thenThrow(new VehiculoDuplicadoException());
        GeneralExceptionHandler exceptionHandler = new GeneralExceptionHandler();

        assertThrows(VehiculoDuplicadoException.class, () -> registrarVehiculoController.registrar(requestDto));

        assertEquals(HttpStatus.CONFLICT, exceptionHandler.handlerVehiculoDuplicado().getStatusCode());
    }
}
