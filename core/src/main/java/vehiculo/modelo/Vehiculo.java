package vehiculo.modelo;

import vehiculo.exception.FechaIngresoFuturaException;
import vehiculo.exception.FechaIngresoNulaException;
import vehiculo.exception.IdNuloException;
import vehiculo.exception.MarcaNulaException;
import vehiculo.exception.PatenteFormatoInvalidoException;
import vehiculo.exception.PatenteNulaException;
import vehiculo.exception.TarifaDiariaInvalidaException;
import vehiculo.exception.TipoVehiculoNuloException;

import java.time.LocalDate;
import java.util.UUID;

public class Vehiculo {
    private final UUID id;
    private final String patente;
    private final String marca;
    private final LocalDate fechaIngreso;
    private final TipoVehiculo tipo;
    private final double tarifaDiaria;

    private Vehiculo(UUID id, String patente, String marca, LocalDate fechaIngreso,
                     TipoVehiculo tipo, double tarifaDiaria) {
        this.id = id;
        this.patente = patente;
        this.marca = marca;
        this.fechaIngreso = fechaIngreso;
        this.tipo = tipo;
        this.tarifaDiaria = tarifaDiaria;
    }

    public static Vehiculo factory(String patente, String marca, LocalDate fechaIngreso,
                                   TipoVehiculo tipo, double tarifaDiaria) {
        validarDatos(patente, marca, fechaIngreso, tipo, tarifaDiaria);
        return new Vehiculo(UUID.randomUUID(), patente, marca, fechaIngreso, tipo, tarifaDiaria);
    }

    public static Vehiculo reconstruir(UUID id, String patente, String marca, LocalDate fechaIngreso,
                                       TipoVehiculo tipo, double tarifaDiaria) {
        if (id == null) {
            throw new IdNuloException();
        }
        validarDatos(patente, marca, fechaIngreso, tipo, tarifaDiaria);
        return new Vehiculo(id, patente, marca, fechaIngreso, tipo, tarifaDiaria);
    }

    private static void validarDatos(String patente, String marca, LocalDate fechaIngreso,
                                     TipoVehiculo tipo, double tarifaDiaria) {
        if (patente == null) {
            throw new PatenteNulaException();
        }
        if (patente.isBlank() || !patente.matches("[A-Z]{2}[0-9]{3}[A-Z]{2}")) {
            throw new PatenteFormatoInvalidoException();
        }
        if (marca == null || marca.isBlank()) {
            throw new MarcaNulaException();
        }
        if (fechaIngreso == null) {
            throw new FechaIngresoNulaException();
        }
        if (fechaIngreso.isAfter(LocalDate.now())) {
            throw new FechaIngresoFuturaException();
        }
        if (tipo == null) {
            throw new TipoVehiculoNuloException();
        }
        if (!(tarifaDiaria > 0) || tarifaDiaria < tarifaMinima(tipo)) {
            throw new TarifaDiariaInvalidaException();
        }
    }

    private static double tarifaMinima(TipoVehiculo tipo) {
        return switch (tipo) {
            case AUTO -> 30000;
            case UTILITARIO -> 45000;
            case CAMIONETA -> 55000;
        };
    }

    public UUID getId() {
        return id;
    }

    public String getPatente() {
        return patente;
    }

    public String getMarca() {
        return marca;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public TipoVehiculo getTipo() {
        return tipo;
    }

    public double getTarifaDiaria() {
        return tarifaDiaria;
    }
}
