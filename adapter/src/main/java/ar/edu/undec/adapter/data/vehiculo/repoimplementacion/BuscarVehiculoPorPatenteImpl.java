package ar.edu.undec.adapter.data.vehiculo.repoimplementacion;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.BuscarVehiculoPorPatenteRepository;

import java.util.Optional;

@Repository
public class BuscarVehiculoPorPatenteImpl implements BuscarVehiculoPorPatenteRepository {
    private final VehiculoRepositoryJpa vehiculoRepositoryJpa;
    private final VehiculoDataMapper vehiculoDataMapper;

    public BuscarVehiculoPorPatenteImpl(VehiculoRepositoryJpa vehiculoRepositoryJpa,
                                        VehiculoDataMapper vehiculoDataMapper) {
        this.vehiculoRepositoryJpa = vehiculoRepositoryJpa;
        this.vehiculoDataMapper = vehiculoDataMapper;
    }

    @Override
    public Optional<Vehiculo> findByPatente(String patente) {
        try {
            return vehiculoRepositoryJpa.findByPatente(patente)
                    .map(vehiculoDataMapper::toDomain);
        } catch (DataAccessException ex) {
            throw new DataBaseException("No se pudo buscar el vehículo por patente.");
        }
    }
}
