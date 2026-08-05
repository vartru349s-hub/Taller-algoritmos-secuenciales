package tallerpoo.ejercicio5;

public class Vehiculo {
    String placa;
    String marca;
    String modelo;
    double combustible;
    boolean encendido;

    public Vehiculo(String placa, String marca, String modelo, double combustible) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.combustible = combustible;
        this.encendido = false;
    }

    public void encender() {
        if (combustible > 0) {
            encendido = true;
            System.out.println("El vehiculo fue encendido.");
        } else {
            System.out.println("No hay combustible.");
        }
    }

    public void apagar() {
        encendido = false;
        System.out.println("El vehiculo fue apagado.");
    }

    public void recorrer(double kilometros) {
        double combustibleNecesario = kilometros / 10;
        if (encendido && combustibleNecesario <= combustible) {
            combustible = combustible - combustibleNecesario;
            System.out.println("Recorrido realizado: " + kilometros + " km");
        } else {
            System.out.println("No se puede realizar el recorrido.");
        }
    }

    public void mostrarInformacion() {
        System.out.println("Vehiculo: " + marca + " " + modelo);
        System.out.println("Placa: " + placa);
        System.out.println("Combustible: " + combustible + " litros");
        System.out.println("Encendido: " + encendido);
    }
}
