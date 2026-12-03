package vehiculo.exception;

public class FechaIngresoFuturaException extends RuntimeException {
    public FechaIngresoFuturaException() {
        super("La fecha de ingreso no puede ser futura.");
    }
}
