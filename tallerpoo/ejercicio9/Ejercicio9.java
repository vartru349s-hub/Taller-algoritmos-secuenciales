package tallerpoo.ejercicio9;

public class Ejercicio9 {
    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("Sofia", "2026001");
        Asignatura asignatura = new Asignatura("Programacion", 3);
        Inscripcion inscripcion = new Inscripcion(1, estudiante, asignatura);
        inscripcion.mostrarInformacion();
    }
}
