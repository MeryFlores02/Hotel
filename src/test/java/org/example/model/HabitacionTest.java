package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HabitacionTest {

    @Test
    @DisplayName("Crear habitación válida de 3 caracteres iniciando con 1, 2 o 3")
    void shouldCreateValidRoomWhenNumberMatchesFormat() {
        Habitacion habitacion = new Habitacion("205");

        assertNotNull(habitacion);
        assertEquals("205", habitacion.getNumero());
    }

    @Test
    @DisplayName("Rechazar habitación cuando el número está vacío o en blanco")
    void shouldRejectRoomWhenNumberIsBlank() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Habitacion("   ")
        );

        assertEquals("Debe ingresar los datos requeridos", exception.getMessage());
    }

    @Test
    @DisplayName("Rechazar habitación cuando el número no cumple el formato")
    void shouldRejectRoomWhenNumberIsInvalid() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Habitacion("401")
        );

        assertEquals("Ingrese una habitación valida", exception.getMessage());
    }
}