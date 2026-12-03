package ar.edu.undec.adapter.data.vehiculo.repoimplementacion;

import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import org.springframework.stereotype.Repository;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.ListarVehiculosRepository;

import java.util.List;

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
        throw new UnsupportedOperationException();
    }
}
