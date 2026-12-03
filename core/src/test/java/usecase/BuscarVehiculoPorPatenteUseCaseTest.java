package usecase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vehiculo.exception.VehiculoNoEncontradoException;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.BuscarVehiculoPorPatenteRepository;
import vehiculo.usecase.BuscarVehiculoPorPatenteUseCase;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BuscarVehiculoPorPatenteUseCaseTest {
    @Mock
    private BuscarVehiculoPorPatenteRepository buscarVehiculoPorPatenteRepository;

    @InjectMocks
    private BuscarVehiculoPorPatenteUseCase buscarVehiculoPorPatenteUseCase;

    @Test
    void buscarPorPatente_DeberiaRetornarVehiculoCuandoExiste() {
        Vehiculo vehiculo = Vehiculo.factory(
                "AB123CD", "Toyota", LocalDate.of(2025, 5, 10), TipoVehiculo.CAMIONETA, 60000
        );
        when(buscarVehiculoPorPatenteRepository.findByPatente("AB123CD")).thenReturn(Optional.of(vehiculo));

        assertEquals(vehiculo, buscarVehiculoPorPatenteUseCase.buscarPorPatente("AB123CD"));
        verify(buscarVehiculoPorPatenteRepository).findByPatente("AB123CD");
    }

    @Test
    void buscarPorPatente_DeberiaLanzarExcepcionCuandoNoExiste() {
        when(buscarVehiculoPorPatenteRepository.findByPatente("AB123CD")).thenReturn(Optional.empty());

        assertThrows(
                VehiculoNoEncontradoException.class,
                () -> buscarVehiculoPorPatenteUseCase.buscarPorPatente("AB123CD")
        );
        verify(buscarVehiculoPorPatenteRepository).findByPatente("AB123CD");
    }
}
