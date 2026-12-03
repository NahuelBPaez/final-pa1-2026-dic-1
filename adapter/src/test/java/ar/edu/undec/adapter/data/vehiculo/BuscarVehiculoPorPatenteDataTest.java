package ar.edu.undec.adapter.data.vehiculo;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import ar.edu.undec.adapter.data.vehiculo.repoimplementacion.BuscarVehiculoPorPatenteImpl;
import ar.edu.undec.adapter.factory.FactoryVehiculoAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;
import vehiculo.modelo.Vehiculo;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BuscarVehiculoPorPatenteDataTest {
    @Mock
    private VehiculoRepositoryJpa vehiculoRepositoryJpa;

    @Mock
    private VehiculoDataMapper vehiculoDataMapper;

    @InjectMocks
    private BuscarVehiculoPorPatenteImpl buscarVehiculoPorPatenteImpl;

    @Test
    void findByPatente_CuandoExiste_RetornaVehiculoMapeado() {
        VehiculoEntity entity = FactoryVehiculoAdapter.sampleEntity(1);
        Vehiculo vehiculo = FactoryVehiculoAdapter.sampleCore(1);
        when(vehiculoRepositoryJpa.findByPatente(entity.getPatente())).thenReturn(Optional.of(entity));
        when(vehiculoDataMapper.toDomain(entity)).thenReturn(vehiculo);

        assertEquals(Optional.of(vehiculo), buscarVehiculoPorPatenteImpl.findByPatente(entity.getPatente()));
        verify(vehiculoRepositoryJpa).findByPatente(entity.getPatente());
    }

    @Test
    void findByPatente_CuandoNoExiste_RetornaOptionalVacio() {
        when(vehiculoRepositoryJpa.findByPatente("AB100CD")).thenReturn(Optional.empty());

        assertEquals(Optional.empty(), buscarVehiculoPorPatenteImpl.findByPatente("AB100CD"));
        verify(vehiculoRepositoryJpa).findByPatente("AB100CD");
    }

    @Test
    void findByPatente_FallaDeBaseDeDatos_LanzaDataBaseException() {
        when(vehiculoRepositoryJpa.findByPatente("AB100CD"))
                .thenThrow(new DataAccessResourceFailureException("database failure"));

        assertThrows(
                DataBaseException.class,
                () -> buscarVehiculoPorPatenteImpl.findByPatente("AB100CD")
        );
    }
}
