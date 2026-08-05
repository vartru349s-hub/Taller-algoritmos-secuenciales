package tallerpoo.ejercicio7;

public class Mascota {
    String nombre;
    String especie;
    int edad;
    double peso;
    String propietario;
    int cantidadConsultas;

    public Mascota(String nombre, String especie, int edad, double peso, String propietario) {
        this.nombre = nombre;
        this.especie = especie;
        this.propietario = propietario;
        this.cantidadConsultas = 0;

        if (edad >= 0) {
            this.edad = edad;
        } else {
            this.edad = 0;
        }

        if (peso >= 0) {
            this.peso = peso;
        } else {
            this.peso = 0;
        }
    }

    public void registrarConsulta(String motivo) {
        cantidadConsultas = cantidadConsultas + 1;
        System.out.println("Consulta registrada. Motivo: " + motivo);
    }

    public void mostrarInformacion() {
        System.out.println("Mascota: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Edad: " + edad + " anos");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Propietario: " + propietario);
        System.out.println("Consultas: " + cantidadConsultas);
    }
}
