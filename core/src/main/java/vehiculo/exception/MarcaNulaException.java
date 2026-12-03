package vehiculo.exception;

public class MarcaNulaException extends RuntimeException {
    public MarcaNulaException() {
        super("La marca del vehículo no puede ser nula.");
    }
}
