package org.example.model;

import java.util.Objects;

public class Habitacion {

    public static final String MSG_DATOS_REQUERIDOS = "Debe ingresar los datos requeridos";
    public static final String MSG_HABITACION_INVALIDA = "Ingrese una habitación valida";

    private final String numero;

    public Habitacion(String numero) {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException(MSG_DATOS_REQUERIDOS);
        }

        String limpio = numero.trim();
        if (!limpio.matches("[1-3][0-9]{2}")) {
            throw new IllegalArgumentException(MSG_HABITACION_INVALIDA);
        }

        this.numero = limpio;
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