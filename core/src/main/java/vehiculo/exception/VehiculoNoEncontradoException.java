package vehiculo.exception;

public class VehiculoNoEncontradoException extends RuntimeException {
    public VehiculoNoEncontradoException() {
        super("No se encontró un vehículo con la patente indicada.");
    }
}
