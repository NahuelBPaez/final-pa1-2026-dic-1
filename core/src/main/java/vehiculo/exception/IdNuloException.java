package vehiculo.exception;

public class IdNuloException extends RuntimeException {
    public IdNuloException() {
        super("El id del vehículo no puede ser nulo.");
    }
}
