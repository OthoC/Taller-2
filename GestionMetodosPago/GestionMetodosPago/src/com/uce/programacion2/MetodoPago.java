package com.uce.programacion2;

public abstract class MetodoPago implements Reembolsable {

    private final String idAuditoria;
    private String titular;
    protected double saldoDisponible;

    private static int contador;

    static {
        contador = 0;
        System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
    }

    {
        contador++;

        StringBuilder sb = new StringBuilder("AUD-");
        String numero = String.valueOf(contador);

        for (int i = numero.length(); i < 8; i++) {
            sb.append("0");
        }
        sb.append(numero);

        idAuditoria = sb.toString();

        System.out.println("Instancia: " + contador);
        System.out.println("ID: " + idAuditoria);
    }

    public MetodoPago(String titular, double saldoDisponible) {
        this.titular = titular;
        this.saldoDisponible = saldoDisponible;
    }

    public abstract void procesarPago(double monto);

    public void procesarPago(double monto, String moneda) {

        double tasa = 1;

        if (moneda.equals("EUR")) {
            tasa = 1.10;
        } else if (moneda.equals("MXN")) {
            tasa = 0.055;
        }

        double conversion = monto * tasa;

        System.out.println("Moneda original: " + moneda);
        System.out.println("Monto original: " + monto);
        System.out.println("Tasa aplicada: " + tasa);
        System.out.println("Monto convertido: " + conversion + " USD");

        procesarPago(conversion);
    }

    @Override
    public void reembolsar(double monto) {

        if (monto > 0) {

            saldoDisponible += monto;

            System.out.println("\nReembolso aprobado.");
            System.out.println("Monto devuelto: " + monto);
            System.out.println("Nuevo saldo: " + saldoDisponible);

        } else {
            System.out.println("Monto de reembolso invalido.");
        }
    }

    public void mostrarInformacion() {
        System.out.println("ID: " + idAuditoria);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldoDisponible);
    }

    public String getIdAuditoria() {
        return idAuditoria;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldoDisponible() {
        return saldoDisponible;
    }

    public static int getContador() {
        return contador;
    }
}
