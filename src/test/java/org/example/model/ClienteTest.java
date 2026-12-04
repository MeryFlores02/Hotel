package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ClienteTest {

    @Test
    @DisplayName("Crear cliente válido con al menos 4 caracteres alfabéticos")
    void shouldCreateValidClientWhenNameHasAtLeastFourLetters() {
        Cliente cliente = new Cliente("Carlos");

        assertNotNull(cliente);
        assertEquals("Carlos", cliente.getNombre());
    }

    @Test
    @DisplayName("Rechazar cliente cuando el nombre está vacío o en blanco")
    void shouldRejectClientWhenNameIsBlank() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Cliente("   ")
        );

        assertEquals("Debe ingresar los datos requeridos", exception.getMessage());
    }

    @Test
    @DisplayName("Rechazar cliente cuando el nombre tiene menos de 4 caracteres alfabéticos")
    void shouldRejectClientWhenNameHasLessThanFourLetters() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Cliente("Ana")
        );

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                exception.getMessage()
        );
    }
}