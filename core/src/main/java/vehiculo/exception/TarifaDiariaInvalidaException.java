package vehiculo.exception;

public class TarifaDiariaInvalidaException extends RuntimeException {
    public TarifaDiariaInvalidaException() {
        super("La tarifa diaria no cumple el mínimo requerido para el tipo de vehículo.");
    }
}
