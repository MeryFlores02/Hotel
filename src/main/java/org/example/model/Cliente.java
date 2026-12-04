package org.example.model;

import java.util.Objects;

public class Cliente {

    public static final String MSG_DATOS_REQUERIDOS = "Debe ingresar los datos requeridos";
    public static final String MSG_NOMBRE_CORTO = "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
    private static final int MINIMO_CARACTERES_ALFABETICOS = 4;
    private final String nombre;

    public Cliente(String nombre) {

        if (esTextoVacio(nombre)) {
            throw new IllegalArgumentException(MSG_DATOS_REQUERIDOS);
        }

        String nombreNormalizado = nombre.trim();
        if (contarLetras(nombreNormalizado) < MINIMO_CARACTERES_ALFABETICOS) {
            throw new IllegalArgumentException(MSG_NOMBRE_CORTO);
        }

        this.nombre = nombreNormalizado;
    }

    private boolean esTextoVacio(String valor) {
        return valor == null || valor.isBlank();
    }

    private long contarLetras(String texto) {
        return texto.chars()
                .filter(Character::isLetter)
                .count();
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