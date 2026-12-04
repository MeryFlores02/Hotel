package org.example.model;

import java.time.LocalDate;

public class RegistroHabitacionService {

    public String registrar(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (esBlanco(numeroHabitacion) || esBlanco(nombreCliente) || fechaReserva == null) {
            return Reserva.MSG_DATOS_REQUERIDOS;
        }

        try {
            Habitacion habitacion = new Habitacion(numeroHabitacion);
            Cliente cliente = new Cliente(nombreCliente);
            Reserva reserva = new Reserva(cliente, habitacion, fechaReserva);
            return reserva.getMensajeConfirmacion();
        } catch (IllegalArgumentException ex) {
            return ex.getMessage();
        }
    }

    private boolean esBlanco(String valor) {
        return valor == null || valor.isBlank();
    }
}