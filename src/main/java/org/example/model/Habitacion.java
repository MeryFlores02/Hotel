package org.example.model;

import java.util.Objects;

public class Habitacion {

    public static final String MSG_HABITACION_INVALIDA = "Ingrese una habitación valida";
    private static final String PATRON_HABITACION = "[1-3][0-9]{2}";

    private final String numero;

    public Habitacion(String numero) {
        String numeroNormalizado = numero.trim();
        if (!esNumeroValido(numeroNormalizado)) {
            throw new IllegalArgumentException(MSG_HABITACION_INVALIDA);
        }
        this.numero = numeroNormalizado;
    }

    private boolean esNumeroValido(String valor) {
        return valor.matches(PATRON_HABITACION);
    }

    public String getNumero() {
        return numero;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Habitacion that)) return false;
        return Objects.equals(numero, that.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }

    @Override
    public String toString() {
        return "Habitacion{numero='" + numero + "'}";
    }
}