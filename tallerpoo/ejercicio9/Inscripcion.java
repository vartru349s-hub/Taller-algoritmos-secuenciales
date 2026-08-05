package tallerpoo.ejercicio9;

public class Inscripcion {
    int numero;
    Estudiante estudiante;
    Asignatura asignatura;

    public Inscripcion(int numero, Estudiante estudiante, Asignatura asignatura) {
        this.numero = numero;
        this.estudiante = estudiante;
        this.asignatura = asignatura;
    }

    public void mostrarInformacion() {
        System.out.println("Inscripcion numero: " + numero);
        estudiante.mostrarInformacion();
        asignatura.mostrarInformacion();
    }
}
