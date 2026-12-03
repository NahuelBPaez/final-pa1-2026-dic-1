package vehiculo.exception;

public class TipoVehiculoNuloException extends RuntimeException {
    public TipoVehiculoNuloException() {
        super("El tipo de vehículo no puede ser nulo.");
    }
}
