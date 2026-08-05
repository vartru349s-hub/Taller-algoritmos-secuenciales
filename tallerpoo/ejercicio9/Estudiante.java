package tallerpoo.ejercicio9;

public class Estudiante {
    String nombre;
    String codigo;

    public Estudiante(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
    }

    public void mostrarInformacion() {
        System.out.println("Estudiante: " + nombre);
        System.out.println("Codigo: " + codigo);
    }
}
