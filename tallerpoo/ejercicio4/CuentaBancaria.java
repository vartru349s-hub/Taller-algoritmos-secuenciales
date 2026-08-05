package tallerpoo.ejercicio4;

public class CuentaBancaria {
    String numeroCuenta;
    String titular;
    double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
            System.out.println("Deposito realizado: $" + valor);
        }
    }

    public void retirar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo = saldo - valor;
            System.out.println("Retiro realizado: $" + valor);
        } else {
            System.out.println("No es posible realizar el retiro.");
        }
    }

    public void mostrarInformacion() {
        System.out.println("Cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: $" + saldo);
    }
}
