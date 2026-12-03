package vehiculo.exception;

public class VehiculoDuplicadoException extends RuntimeException {
    public VehiculoDuplicadoException() {
        super("Ya existe un vehículo registrado con esa patente.");
    }
}
