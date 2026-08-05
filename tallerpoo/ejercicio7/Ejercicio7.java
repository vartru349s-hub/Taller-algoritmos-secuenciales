package tallerpoo.ejercicio7;

public class Ejercicio7 {
    public static void main(String[] args) {
        Mascota mascota = new Mascota("Luna", "Perro", 3, 12.5, "Maria");
        mascota.registrarConsulta("Vacunacion");
        mascota.mostrarInformacion();
    }
}
