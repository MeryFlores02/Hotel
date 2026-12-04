package org.example.model;

import java.util.Objects;

public class Habitacion {

    public static final String MSG_DATOS_REQUERIDOS = "Debe ingresar los datos requeridos";
    public static final String MSG_HABITACION_INVALIDA = "Ingrese una habitación valida";

    private final String numero;

    public Habitacion(String numero) {
        this.numero = numero.trim();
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