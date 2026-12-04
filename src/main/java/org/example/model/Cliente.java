package org.example.model;

import java.util.Objects;

public class Cliente {

    public static final String MSG_DATOS_REQUERIDOS = "Debe ingresar los datos requeridos";
    public static final String MSG_NOMBRE_CORTO = "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";

    private final String nombre;

    public Cliente(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(MSG_DATOS_REQUERIDOS);
        }

        long cantidadLetras = nombre.trim()
                .chars()
                .filter(Character::isLetter)
                .count();

        if (cantidadLetras < 4) {
            throw new IllegalArgumentException(MSG_NOMBRE_CORTO);
        }

        this.nombre = nombre.trim();
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cliente that)) return false;
        return Objects.equals(nombre, that.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }

    @Override
    public String toString() {
        return "Cliente{nombre='" + nombre + "'}";
    }
}