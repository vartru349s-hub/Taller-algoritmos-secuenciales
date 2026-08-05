package tallerpoo.ejercicio5;

public class Ejercicio5 {
    public static void main(String[] args) {
        Vehiculo vehiculo = new Vehiculo("ABC123", "Renault", "Logan", 20);
        vehiculo.mostrarInformacion();
        vehiculo.encender();
        vehiculo.recorrer(50);
        vehiculo.apagar();
        vehiculo.mostrarInformacion();
    }
}
