package vehiculo.usecase;

import vehiculo.input.ListarVehiculosInput;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.ListarVehiculosRepository;

import java.util.List;

public class ListarVehiculosUseCase implements ListarVehiculosInput {
    public ListarVehiculosUseCase(ListarVehiculosRepository repository) {
    }

    @Override
    public List<Vehiculo> listarVehiculos() {
        throw new UnsupportedOperationException();
    }
}
