package ar.edu.undec.adapter.service.vehiculo;

import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.Test;
import vehiculo.modelo.TipoVehiculo;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VehiculoDTOJsonTest {
    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    @Test
    void json_DeserializaYSerializaVehiculoDTOConLosNombresEsperados() throws Exception {
        String json = """
                {
                  "id": "123e4567-e89b-12d3-a456-426614174000",
                  "patente": "AB123CD",
                  "marca": "Toyota",
                  "fecha_ingreso": "2025-05-10",
                  "tipo": "CAMIONETA",
                  "tarifa_diaria": 60000.0
                }
                """;

        VehiculoDTO dto = objectMapper.readValue(json, VehiculoDTO.class);

        assertEquals(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"), dto.getId());
        assertEquals("AB123CD", dto.getPatente());
        assertEquals("Toyota", dto.getMarca());
        assertEquals(LocalDate.of(2025, 5, 10), dto.getFechaIngreso());
        assertEquals(TipoVehiculo.CAMIONETA, dto.getTipo());
        assertEquals(60000, dto.getTarifaDiaria());
        JsonNode expected = objectMapper.readTree(json);
        JsonNode serialized = objectMapper.readTree(objectMapper.writeValueAsString(dto));
        assertEquals(expected, serialized);
    }
}
