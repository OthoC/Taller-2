package com.uce.programacion2;

public class TransferenciaBancaria extends MetodoPago {

    private final double comision = 1.50;

    public TransferenciaBancaria(String titular, double saldoDisponible) {

        super(titular, saldoDisponible);
    }

    @Override
    public void procesarPago(double monto) {

        System.out.println("\n--- TRANSFERENCIA BANCARIA ---");

        if (monto <= 0) {

            System.out.println("Monto invalido.");

        } else {

            double total = monto + comision;

            if (saldoDisponible >= total) {

                saldoDisponible -= total;

                System.out.println("Transferencia aprobada.");
                System.out.println("Monto: " + monto);
                System.out.println("Comision: " + comision);
                System.out.println("Total: " + total);
                System.out.println("Nuevo saldo: " + saldoDisponible);

            } else {

                System.out.println("Fondos insuficientes.");
            }
        }
    }
}
