package tallerpoo.ejercicio8;

public class Ejercicio8 {
    public static void main(String[] args) {
        Plato plato = new Plato("Bandeja paisa", 25000);
        Pedido pedido = new Pedido(1, "05/08/2026", "Camila", plato);
        pedido.mostrarInformacion();
    }
}
