package ar.edu.undec.adapter.handler;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GeneralExceptionHandlerTest {
    private final GeneralExceptionHandler handler = new GeneralExceptionHandler();

    @Test
    void dataBaseException_DeberiaResponderInternalServerError() {
        DataBaseException exception = new DataBaseException("No se pudo guardar el vehículo.");

        assertEquals(
                HttpStatus.INTERNAL_SERVER_ERROR,
                handler.handlerDataBaseException(exception).getStatusCode()
        );
    }
}
