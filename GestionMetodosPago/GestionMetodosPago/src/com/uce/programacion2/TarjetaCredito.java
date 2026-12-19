package com.uce.programacion2;

public class TarjetaCredito extends MetodoPago {

    private double limiteCredito;

    public TarjetaCredito(String titular, double saldoDisponible,
                          double limiteCredito) {

        super(titular, saldoDisponible);
        this.limiteCredito = limiteCredito;
    }

    @Override
    public void procesarPago(double monto) {

        System.out.println("\n--- PAGO CON TARJETA ---");

        if (monto <= 0) {
            System.out.println("Monto invalido.");
        }
        else if (monto <= saldoDisponible + limiteCredito) {

            saldoDisponible -= monto;

            System.out.println("Pago aprobado.");
            System.out.println("Monto: " + monto);
            System.out.println("Saldo restante: " + saldoDisponible);

        }
        else {
            System.out.println("Limite de credito superado.");
        }
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }
}
