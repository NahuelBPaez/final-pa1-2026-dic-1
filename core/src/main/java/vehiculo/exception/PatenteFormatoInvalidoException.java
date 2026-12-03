package vehiculo.exception;

public class PatenteFormatoInvalidoException extends RuntimeException {
    public PatenteFormatoInvalidoException() {
        super("La patente debe tener el formato AA999AA.");
    }
}
