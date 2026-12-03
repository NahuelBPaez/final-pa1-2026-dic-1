package ar.edu.undec.adapter.data.vehiculo;

import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import ar.edu.undec.adapter.data.vehiculo.repoimplementacion.RegistrarVehiculoImpl;
import ar.edu.undec.adapter.factory.FactoryVehiculoAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vehiculo.modelo.Vehiculo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RegistrarVehiculoDataTest {

    @Mock
    private VehiculoRepositoryJpa vehiculoRepositoryJpa;

    @Mock
    private VehiculoDataMapper vehiculoDataMapper;

    @InjectMocks
    private RegistrarVehiculoImpl registrarVehiculoImpl;

    @Test
    void guardar_ProcesoCorrecto_DevuelveVehiculoGuardado() {
        Vehiculo vehiculoCore = FactoryVehiculoAdapter.sampleCore(1);
        VehiculoEntity entity = FactoryVehiculoAdapter.sampleEntity(1);

        when(vehiculoDataMapper.toEntity(vehiculoCore)).thenReturn(entity);
        when(vehiculoRepositoryJpa.save(entity)).thenReturn(entity);
        when(vehiculoDataMapper.toDomain(entity)).thenReturn(vehiculoCore);

        Vehiculo resultado = registrarVehiculoImpl.guardar(vehiculoCore);

        assertNotNull(resultado);
        assertEquals(vehiculoCore.getPatente(), resultado.getPatente());
        verify(vehiculoRepositoryJpa).save(any(VehiculoEntity.class));
    }

    // TODO: Agregar tests para existsByPatente, falla de base de datos (DataBaseException),
    // y crear los tests para ListarVehiculosImpl y BuscarVehiculoPorPatenteImpl.
}
