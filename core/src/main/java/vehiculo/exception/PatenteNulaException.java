package vehiculo.exception;

public class PatenteNulaException extends RuntimeException {
    public PatenteNulaException() {
        super("La patente no puede ser nula.");
    }
}
