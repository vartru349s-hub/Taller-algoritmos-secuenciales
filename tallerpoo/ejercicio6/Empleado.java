package tallerpoo.ejercicio6;

public class Empleado {
    String nombre;
    String cargo;
    double salarioBase;
    int horasExtras;
    double valorHoraExtra;

    public Empleado(String nombre, String cargo, double salarioBase,
            int horasExtras, double valorHoraExtra) {
        this.nombre = nombre;
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.horasExtras = horasExtras;
        this.valorHoraExtra = valorHoraExtra;
    }

    public double calcularSalarioFinal() {
        return salarioBase + (horasExtras * valorHoraExtra);
    }

    public void mostrarInformacion() {
        System.out.println("Empleado: " + nombre);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salario base: $" + salarioBase);
        System.out.println("Horas extras: " + horasExtras);
        System.out.println("Salario final: $" + calcularSalarioFinal());
    }
}
