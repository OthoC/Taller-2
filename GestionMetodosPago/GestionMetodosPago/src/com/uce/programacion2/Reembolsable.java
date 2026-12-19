package com.uce.programacion2;

public interface Reembolsable {

    int DIAS_DEVOLUCION = 30;

    void reembolsar(double monto);

    default void mostrarPolitica() {
        System.out.println("Dias para devolucion: " + DIAS_DEVOLUCION);
    }
}
