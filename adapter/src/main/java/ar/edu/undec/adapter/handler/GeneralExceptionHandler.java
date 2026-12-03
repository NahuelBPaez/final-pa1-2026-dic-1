package ar.edu.undec.adapter.handler;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.exception.FailedMapperException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import vehiculo.exception.FechaIngresoFuturaException;
import vehiculo.exception.FechaIngresoNulaException;
import vehiculo.exception.IdNuloException;
import vehiculo.exception.MarcaNulaException;
import vehiculo.exception.PatenteFormatoInvalidoException;
import vehiculo.exception.PatenteNulaException;
import vehiculo.exception.TarifaDiariaInvalidaException;
import vehiculo.exception.TipoVehiculoNuloException;
import vehiculo.exception.VehiculoDuplicadoException;
import vehiculo.exception.VehiculoNoEncontradoException;

@ControllerAdvice
public class GeneralExceptionHandler {

    @ExceptionHandler({FailedMapperException.class, PatenteNulaException.class, PatenteFormatoInvalidoException.class,
            IdNuloException.class, MarcaNulaException.class,
            FechaIngresoNulaException.class, FechaIngresoFuturaException.class,
            TipoVehiculoNuloException.class, TarifaDiariaInvalidaException.class})
    public ResponseEntity<?> handlerBadRequest(RuntimeException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    @ExceptionHandler(DataBaseException.class)
    public ResponseEntity<?> handlerDataBaseException(DataBaseException ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
    }

    @ExceptionHandler(VehiculoDuplicadoException.class)
    public ResponseEntity<?> handlerVehiculoDuplicado() {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body("Ya existe un vehículo registrado con esa patente.");
    }

    @ExceptionHandler(VehiculoNoEncontradoException.class)
    public ResponseEntity<?> handlerVehiculoNoEncontrado(VehiculoNoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
