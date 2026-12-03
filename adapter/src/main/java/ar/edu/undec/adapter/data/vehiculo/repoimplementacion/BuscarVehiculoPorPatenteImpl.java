package ar.edu.undec.adapter.data.vehiculo.repoimplementacion;

import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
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
        throw new UnsupportedOperationException();
    }
}
