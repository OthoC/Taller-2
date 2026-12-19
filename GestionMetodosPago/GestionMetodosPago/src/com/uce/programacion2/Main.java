package com.uce.programacion2;

public class Main {

    public static void main(String[] args) {

        MetodoPago[] metodos = new MetodoPago[2];

        metodos[0] = new TarjetaCredito("Otho", 500, 1000);

        metodos[1] = new TransferenciaBancaria("Carlos", 800);

        System.out.println("\n===== METODOS DE PAGO =====");

        for (int i = 0; i < metodos.length; i++) {

            metodos[i].mostrarInformacion();
        }

        System.out.println("\n===== PAGOS =====");

        for (int i = 0; i < metodos.length; i++) {

            metodos[i].procesarPago(200);
        }

        System.out.println("\n===== PAGO MULTIMONEDA =====");

        metodos[0].procesarPago(100, "EUR");

        System.out.println("\n===== REEMBOLSOS =====");

        for (int i = 0; i < metodos.length; i++) {

            if (metodos[i] instanceof Reembolsable) {

                Reembolsable objeto = (Reembolsable) metodos[i];

                objeto.mostrarPolitica();

                objeto.reembolsar(100);

            } else {

                System.out.println(
                    "Este metodo de pago no permite reembolsos."
                );
            }
        }

        System.out.println("\n===== AUDITORIA =====");

        System.out.println(
            "Total de metodos creados: " +
            MetodoPago.getContador()
        );
    }
}
