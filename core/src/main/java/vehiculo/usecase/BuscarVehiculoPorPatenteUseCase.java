package vehiculo.usecase;

import vehiculo.input.BuscarVehiculoPorPatenteInput;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.BuscarVehiculoPorPatenteRepository;

public class BuscarVehiculoPorPatenteUseCase implements BuscarVehiculoPorPatenteInput {
    public BuscarVehiculoPorPatenteUseCase(BuscarVehiculoPorPatenteRepository repository) {
    }

    @Override
    public Vehiculo buscarPorPatente(String patente) {
        throw new UnsupportedOperationException();
    }
}
