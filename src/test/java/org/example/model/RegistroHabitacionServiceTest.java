package org.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RegistroHabitacionServiceTest {

    private RegistroHabitacionService service;

    @BeforeEach
    void setUp() {
        service = new RegistroHabitacionService();
    }

    @Test
    @DisplayName("1. Número de habitación inválido")
    void shouldReturnInvalidRoomMessage() {
        String resultado = service.registrar("401", "Carlos", LocalDate.now().plusDays(2));
        assertEquals("Ingrese una habitación valida", resultado);
    }

    @Test
    @DisplayName("2. Nombre del cliente con menos de 4 caracteres alfabéticos")
    void shouldReturnShortClientNameMessage() {
        String resultado = service.registrar("101", "Ana", LocalDate.now().plusDays(2));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }

    @Test
    @DisplayName("3. Fecha de reserva no mayor a la fecha actual")
    void shouldReturnInvalidDateMessage() {
        String resultado = service.registrar("101", "Carlos", LocalDate.now());
        assertEquals("Debe ingresar una fecha valida", resultado);
    }

    @Test
    @DisplayName("4. Registro válido")
    void shouldReturnSuccessMessageWhenDataIsValid() {
        String resultado = service.registrar("101", "Carlos", LocalDate.now().plusDays(2));
        assertEquals("El registro ha sido exitoso", resultado);
    }

    @Test
    @DisplayName("5. Valor en blanco en cualquier campo")
    void shouldReturnRequiredDataMessageWhenFieldIsBlank() {
        String resultado = service.registrar("   ", "Carlos", LocalDate.now().plusDays(2));
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }
}