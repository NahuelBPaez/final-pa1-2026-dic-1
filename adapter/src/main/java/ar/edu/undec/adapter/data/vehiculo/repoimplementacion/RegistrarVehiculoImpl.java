package ar.edu.undec.adapter.data.vehiculo.repoimplementacion;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.RegistrarVehiculoRepository;

@Repository
public class RegistrarVehiculoImpl implements RegistrarVehiculoRepository {
    private final VehiculoRepositoryJpa vehiculoRepositoryJpa;
    private final VehiculoDataMapper vehiculoDataMapper;

    public RegistrarVehiculoImpl(VehiculoRepositoryJpa vehiculoRepositoryJpa,
                                 VehiculoDataMapper vehiculoDataMapper) {
        this.vehiculoRepositoryJpa = vehiculoRepositoryJpa;
        this.vehiculoDataMapper = vehiculoDataMapper;
    }

    @Override
    public boolean existsByPatente(String patente) {
        try {
            return vehiculoRepositoryJpa.existsByPatente(patente);
        } catch (DataAccessException ex) {
            throw new DataBaseException("No se pudo consultar la existencia del vehículo.");
        }
    }

    @Override
    public Vehiculo guardar(Vehiculo vehiculo) {
        try {
            VehiculoEntity entity = vehiculoDataMapper.toEntity(vehiculo);
            VehiculoEntity savedEntity = vehiculoRepositoryJpa.save(entity);
            return vehiculoDataMapper.toDomain(savedEntity);
        } catch (DataAccessException ex) {
            throw new DataBaseException("No se pudo guardar el vehículo.");
        }
    }
}
