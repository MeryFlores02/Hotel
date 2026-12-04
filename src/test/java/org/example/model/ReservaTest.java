package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReservaTest {

    @Test
    @DisplayName("Crear reserva válida con fecha posterior a hoy")
    void shouldCreateValidReservationWhenDateIsAfterToday() {
        Cliente cliente = new Cliente("Carlos");
        Habitacion habitacion = new Habitacion("101");
        LocalDate fechaFutura = crearFechaFutura();

        Reserva reserva = new Reserva(cliente, habitacion, fechaFutura);

        assertNotNull(reserva);
        assertEquals(cliente, reserva.getCliente());
        assertEquals(habitacion, reserva.getHabitacion());
        assertEquals(fechaFutura, reserva.getFechaReserva());
        assertEquals("El registro ha sido exitoso", reserva.getMensajeConfirmacion());
    }

    private LocalDate crearFechaFutura() {
        return LocalDate.now().plusDays(2);
    }

    @Test
    @DisplayName("Rechazar reserva cuando falta algún dato obligatorio")
    void shouldRejectReservationWhenRequiredDataIsMissing() {
        Cliente cliente = new Cliente("Carlos");
        Habitacion habitacion = new Habitacion("101");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Reserva(cliente, habitacion, null)
        );

        assertEquals("Debe ingresar los datos requeridos", exception.getMessage());
    }

    @Test
    @DisplayName("Rechazar reserva cuando la fecha no es mayor a la fecha actual")
    void shouldRejectReservationWhenDateIsNotAfterToday() {
        Cliente cliente = new Cliente("Carlos");
        Habitacion habitacion = new Habitacion("101");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Reserva(cliente, habitacion, LocalDate.now())
        );

        assertEquals("Debe ingresar una fecha valida", exception.getMessage());
    }
}