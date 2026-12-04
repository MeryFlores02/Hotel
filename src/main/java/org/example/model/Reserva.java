package org.example.model;

import java.time.LocalDate;
import java.util.Objects;

public class Reserva {

    public static final String MSG_EXITO = "El registro ha sido exitoso";
    public static final String MSG_DATOS_REQUERIDOS = "Debe ingresar los datos requeridos";
    public static final String MSG_FECHA_INVALIDA = "Debe ingresar una fecha valida";

    private final Cliente cliente;
    private final Habitacion habitacion;
    private final LocalDate fechaReserva;

    public Reserva(Cliente cliente, Habitacion habitacion, LocalDate fechaReserva) {
        if (cliente == null || habitacion == null || fechaReserva == null) {
            throw new IllegalArgumentException(MSG_DATOS_REQUERIDOS);
        }

        if (!fechaReserva.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(MSG_FECHA_INVALIDA);
        }

        this.cliente = cliente;
        this.habitacion = habitacion;
        this.fechaReserva = fechaReserva;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public String getMensajeConfirmacion() {
        return MSG_EXITO;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reserva that)) return false;
        return Objects.equals(cliente, that.cliente)
                && Objects.equals(habitacion, that.habitacion)
                && Objects.equals(fechaReserva, that.fechaReserva);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cliente, habitacion, fechaReserva);
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "cliente=" + cliente +
                ", habitacion=" + habitacion +
                ", fechaReserva=" + fechaReserva +
                '}';
    }
}