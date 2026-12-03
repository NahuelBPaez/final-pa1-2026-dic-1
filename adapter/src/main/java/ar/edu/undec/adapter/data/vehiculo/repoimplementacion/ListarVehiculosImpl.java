package ar.edu.undec.adapter.data.vehiculo.repoimplementacion;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.ListarVehiculosRepository;

import java.util.List;
import java.util.stream.StreamSupport;

@Repository
public class ListarVehiculosImpl implements ListarVehiculosRepository {
    private final VehiculoRepositoryJpa vehiculoRepositoryJpa;
    private final VehiculoDataMapper vehiculoDataMapper;

    public ListarVehiculosImpl(VehiculoRepositoryJpa vehiculoRepositoryJpa,
                               VehiculoDataMapper vehiculoDataMapper) {
        this.vehiculoRepositoryJpa = vehiculoRepositoryJpa;
        this.vehiculoDataMapper = vehiculoDataMapper;
    }

    @Override
    public List<Vehiculo> listarTodos() {
        try {
            Iterable<VehiculoEntity> entities = vehiculoRepositoryJpa.findAll();
            return StreamSupport.stream(entities.spliterator(), false)
                    .map(vehiculoDataMapper::toDomain)
                    .toList();
        } catch (DataAccessException ex) {
            throw new DataBaseException("No se pudo listar los vehículos.");
        }
    }
}
