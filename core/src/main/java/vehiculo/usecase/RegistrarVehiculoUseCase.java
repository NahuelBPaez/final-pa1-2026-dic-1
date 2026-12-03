package vehiculo.usecase;

import vehiculo.input.RegistrarVehiculoInput;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.RegistrarVehiculoRepository;

public class RegistrarVehiculoUseCase implements RegistrarVehiculoInput {
    public RegistrarVehiculoUseCase(RegistrarVehiculoRepository registrarVehiculoRepository) {
    }

    @Override
    public Vehiculo registrar(Vehiculo vehiculo) {
        throw new UnsupportedOperationException();
    }
}
