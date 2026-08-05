package tallerpoo.ejercicio4;

public class Ejercicio4 {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("10001", "Carlos Perez", 500000);
        cuenta.mostrarInformacion();
        cuenta.depositar(100000);
        cuenta.retirar(50000);
        cuenta.mostrarInformacion();
    }
}
