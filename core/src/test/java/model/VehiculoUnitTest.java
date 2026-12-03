package model;

import org.junit.jupiter.api.Test;
import vehiculo.exception.FechaIngresoFuturaException;
import vehiculo.exception.FechaIngresoNulaException;
import vehiculo.exception.IdNuloException;
import vehiculo.exception.MarcaNulaException;
import vehiculo.exception.PatenteFormatoInvalidoException;
import vehiculo.exception.PatenteNulaException;
import vehiculo.exception.TarifaDiariaInvalidaException;
import vehiculo.exception.TipoVehiculoNuloException;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class VehiculoUnitTest {

    @Test
    void factory_DeberiaCrearVehiculoCorrectamente() {
        LocalDate fechaIngreso = LocalDate.of(2025, 5, 10);

        Vehiculo vehiculo = Vehiculo.factory(
                "AB123CD",
                "Toyota",
                fechaIngreso,
                TipoVehiculo.CAMIONETA,
                60000
        );

        assertNotNull(vehiculo);
        assertNotNull(vehiculo.getId());
        assertEquals("AB123CD", vehiculo.getPatente());
        assertEquals("Toyota", vehiculo.getMarca());
        assertEquals(fechaIngreso, vehiculo.getFechaIngreso());
        assertEquals(TipoVehiculo.CAMIONETA, vehiculo.getTipo());
        assertEquals(60000, vehiculo.getTarifaDiaria());
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoPatenteEsNula() {
        assertThrows(
                PatenteNulaException.class,
                () -> Vehiculo.factory(
                        null,
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        60000
                )
        );
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoPatenteTieneFormatoInvalido() {
        assertThrows(
                PatenteFormatoInvalidoException.class,
                () -> Vehiculo.factory(
                        "ABC123",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        60000
                )
        );
    }

    @Test
    void reconstruir_DeberiaCrearVehiculoConIdExistente() {
        UUID id = UUID.randomUUID();

        Vehiculo vehiculo = Vehiculo.reconstruir(
                id, "AB123CD", "Toyota", LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA, 60000
        );

        assertEquals(id, vehiculo.getId());
        assertEquals("AB123CD", vehiculo.getPatente());
        assertEquals("Toyota", vehiculo.getMarca());
    }

    @Test
    void reconstruir_DeberiaLanzarExcepcionCuandoIdEsNulo() {
        assertThrows(IdNuloException.class, () -> Vehiculo.reconstruir(
                null, "AB123CD", "Toyota", LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA, 60000
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoPatenteEstaVacia() {
        assertThrows(PatenteFormatoInvalidoException.class, () -> Vehiculo.factory(
                "", "Toyota", LocalDate.of(2025, 5, 10), TipoVehiculo.CAMIONETA, 60000
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoPatenteEstaEnBlanco() {
        assertThrows(PatenteFormatoInvalidoException.class, () -> Vehiculo.factory(
                "   ", "Toyota", LocalDate.of(2025, 5, 10), TipoVehiculo.CAMIONETA, 60000
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoMarcaEsNula() {
        assertThrows(MarcaNulaException.class, () -> Vehiculo.factory(
                "AB123CD", null, LocalDate.of(2025, 5, 10), TipoVehiculo.CAMIONETA, 60000
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoMarcaEstaVacia() {
        assertThrows(MarcaNulaException.class, () -> Vehiculo.factory(
                "AB123CD", "", LocalDate.of(2025, 5, 10), TipoVehiculo.CAMIONETA, 60000
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoMarcaEstaEnBlanco() {
        assertThrows(MarcaNulaException.class, () -> Vehiculo.factory(
                "AB123CD", "   ", LocalDate.of(2025, 5, 10), TipoVehiculo.CAMIONETA, 60000
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoFechaIngresoEsNula() {
        assertThrows(FechaIngresoNulaException.class, () -> Vehiculo.factory(
                "AB123CD", "Toyota", null, TipoVehiculo.CAMIONETA, 60000
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoFechaIngresoEsFutura() {
        assertThrows(FechaIngresoFuturaException.class, () -> Vehiculo.factory(
                "AB123CD", "Toyota", LocalDate.now().plusDays(1), TipoVehiculo.CAMIONETA, 60000
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoTipoEsNulo() {
        assertThrows(TipoVehiculoNuloException.class, () -> Vehiculo.factory(
                "AB123CD", "Toyota", LocalDate.of(2025, 5, 10), null, 60000
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoTarifaEsCero() {
        assertThrows(TarifaDiariaInvalidaException.class, () -> Vehiculo.factory(
                "AB123CD", "Toyota", LocalDate.of(2025, 5, 10), TipoVehiculo.CAMIONETA, 0
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoTarifaEsNegativa() {
        assertThrows(TarifaDiariaInvalidaException.class, () -> Vehiculo.factory(
                "AB123CD", "Toyota", LocalDate.of(2025, 5, 10), TipoVehiculo.CAMIONETA, -1
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoTarifaAutoEsMenorAlMinimo() {
        assertThrows(TarifaDiariaInvalidaException.class, () -> Vehiculo.factory(
                "AB123CD", "Toyota", LocalDate.of(2025, 5, 10), TipoVehiculo.AUTO, 29999
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoTarifaUtilitarioEsMenorAlMinimo() {
        assertThrows(TarifaDiariaInvalidaException.class, () -> Vehiculo.factory(
                "AB123CD", "Toyota", LocalDate.of(2025, 5, 10), TipoVehiculo.UTILITARIO, 44999
        ));
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoTarifaCamionetaEsMenorAlMinimo() {
        assertThrows(TarifaDiariaInvalidaException.class, () -> Vehiculo.factory(
                "AB123CD", "Toyota", LocalDate.of(2025, 5, 10), TipoVehiculo.CAMIONETA, 54999
        ));
    }

    @Test
    void factory_DeberiaAceptarTarifaMinimaDeAuto() {
        assertEquals(30000, Vehiculo.factory(
                "AB123CD", "Toyota", LocalDate.of(2025, 5, 10), TipoVehiculo.AUTO, 30000
        ).getTarifaDiaria());
    }

    @Test
    void factory_DeberiaAceptarTarifaMinimaDeUtilitario() {
        assertEquals(45000, Vehiculo.factory(
                "AB123CD", "Toyota", LocalDate.of(2025, 5, 10), TipoVehiculo.UTILITARIO, 45000
        ).getTarifaDiaria());
    }

    @Test
    void factory_DeberiaAceptarTarifaMinimaDeCamioneta() {
        assertEquals(55000, Vehiculo.factory(
                "AB123CD", "Toyota", LocalDate.of(2025, 5, 10), TipoVehiculo.CAMIONETA, 55000
        ).getTarifaDiaria());
    }
}
