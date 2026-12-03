package ar.edu.undec.adapter.service.vehiculo.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import vehiculo.modelo.TipoVehiculo;

import java.time.LocalDate;
import java.util.UUID;

public class VehiculoDTO {
    private final UUID id;
    private final String patente;
    private final String marca;

    @JsonProperty("fecha_ingreso")
    private final LocalDate fechaIngreso;

    private final TipoVehiculo tipo;

    @JsonProperty("tarifa_diaria")
    private final double tarifaDiaria;

    @JsonCreator
    public VehiculoDTO(
            @JsonProperty("id") UUID id,
            @JsonProperty("patente") String patente,
            @JsonProperty("marca") String marca,
            @JsonProperty("fecha_ingreso") LocalDate fechaIngreso,
            @JsonProperty("tipo") TipoVehiculo tipo,
            @JsonProperty("tarifa_diaria") double tarifaDiaria) {
        this.id = id;
        this.patente = patente;
        this.marca = marca;
        this.fechaIngreso = fechaIngreso;
        this.tipo = tipo;
        this.tarifaDiaria = tarifaDiaria;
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
