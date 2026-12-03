package vehiculo.output;

import vehiculo.modelo.Vehiculo;

import java.util.Optional;

public interface BuscarVehiculoPorPatenteRepository {
    Optional<Vehiculo> findByPatente(String patente);
}
