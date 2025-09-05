package org.example;
class CuentaBancaria {
    private double saldo;

    public void depositar(double monto) {
        if (monto > 0) {

            saldo += monto;
        }

    }

    public boolean retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            return true;
        }
        return false;
    }
    public double getSaldo(){
        return saldo;
    }

    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.depositar(500);
        cuenta.retirar(200);
        System.out.println("Saldo: " + cuenta.getSaldo());

    }

}